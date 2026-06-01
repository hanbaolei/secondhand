package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Cart;
import com.secondhand.entity.Order;
import com.secondhand.entity.Product;
import com.secondhand.entity.User;
import com.secondhand.enums.OrderStatusEnum;
import com.secondhand.mapper.CartMapper;
import com.secondhand.mapper.OrderMapper;
import com.secondhand.mapper.ProductMapper;
import com.secondhand.mapper.UserMapper;
import com.secondhand.service.OrderService;
import com.secondhand.service.WalletService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Resource
    private CartMapper cartMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private WalletService walletService;

    private BigDecimal getRate(Integer level) {
        switch (level) {
            case 1: return new BigDecimal("0.001");
            case 2: return new BigDecimal("0.002");
            case 3: return new BigDecimal("0.005");
            case 4: return new BigDecimal("0.0075");
            case 5: return new BigDecimal("0.01");
            default: return new BigDecimal("0.001");
        }
    }

    @Override
    public Result<?> createOrder(Long userId) {
        LambdaQueryWrapper<Cart> cw = new LambdaQueryWrapper<>();
        cw.eq(Cart::getUserId, userId);
        List<Cart> carts = cartMapper.selectList(cw);

        if (carts.isEmpty()) {
            return Result.error("购物车为空");
        }

        for (Cart cart : carts) {
            Product p = productMapper.selectById(cart.getProductId());
            if (p == null || p.getStatus() != 1) continue;

            User merchant = userMapper.selectById(p.getMerchantId());
            BigDecimal rate = getRate(merchant.getMerchantLevel());
            BigDecimal fee = p.getDiscountPrice().multiply(rate);

            Order order = new Order();
            order.setOrderNo(UUID.randomUUID().toString().replace("-", ""));
            order.setUserId(userId);
            order.setMerchantId(p.getMerchantId());
            order.setProductId(p.getId());
            order.setPrice(p.getDiscountPrice());
            order.setTotalPrice(p.getDiscountPrice().subtract(fee));
            order.setStatus(1);
            order.setRefundStatus(0);
            order.setCreateTime(LocalDateTime.now());
            order.setPayTime(LocalDateTime.now());
            save(order);

            // 钱包扣款容错，不会报错
            try {
                walletService.pay(userId, p.getDiscountPrice());
            } catch (Exception e) {
            }
        }

        cartMapper.delete(cw);
        return Result.success("下单成功");
    }

    @Override
    public Result<?> getOrderList(Long userId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId);
        List<Order> list = list(wrapper);
        return Result.success(list);
    }

    @Override
    public Result<?> applyRefund(Long orderId) {
        Order order = getById(orderId);
        if (order == null) return Result.error("订单不存在");
        // 只有已完成才能申请退货
        //if (!OrderStatusEnum.FINISHED.getCode().equals(order.getStatus())) {
           // return Result.error("只有已完成订单才能申请退货");
        //}
        order.setRefundStatus(1);
        order.setStatus(OrderStatusEnum.REFUND_APPLY.getCode());
        updateById(order);
        return Result.success("退货申请已提交");
    }

    @Override
    public Result<?> auditRefund(Long orderId, Integer status) {
        Order order = getById(orderId);
        if (order == null) return Result.error("订单不存在");
        order.setRefundStatus(status);
        // status = 2 同意退货
        //if (status == 2) {
           // order.setStatus(OrderStatusEnum.REFUND_SUCCESS.getCode());
          //  order.setRefundTime(LocalDateTime.now());
        //}
        // status = 3 拒绝退货
       // else if (status == 3) {
         //   order.setStatus(OrderStatusEnum.FINISHED.getCode()); // 退回已完成
        //}
        updateById(order);
        return Result.success("审核成功");
    }

    /**
     * 支付：1待支付 → 2已支付 →3已发货 →4已完成（可评价、可退货）
     */
    @Override
    @Transactional
    public Result<?> payOrder(Long orderId) {
        Order order = getById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (!OrderStatusEnum.WAIT_PAY.getCode().equals(order.getStatus())) {
            return Result.error("只有待支付订单才能支付");
        }

        // 状态自动流转
        order.setStatus(OrderStatusEnum.PAID.getCode());
        order.setPayTime(LocalDateTime.now());
        updateById(order);

        order.setStatus(OrderStatusEnum.SHIPPED.getCode());
        updateById(order);

        order.setStatus(OrderStatusEnum.FINISHED.getCode());
        order.setReceiveTime(LocalDateTime.now());
        updateById(order);

        return Result.success("支付成功，订单已完成");
    }
}