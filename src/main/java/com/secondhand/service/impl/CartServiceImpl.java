package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Cart;
import com.secondhand.entity.Product;
import com.secondhand.mapper.CartMapper;
import com.secondhand.service.CartService;
import com.secondhand.service.ProductService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart> implements CartService {

    @Resource
    private ProductService productService;

    @Override
    public Result<?> addCart(Long userId, Long productId) {
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProductId(productId);
        cart.setQuantity(1);
        save(cart);
        return Result.success("加入购物车成功");
    }

    @Override
    public Result<?> getCartList(Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        List<Cart> cartList = list(wrapper);

        // 【安全增强，不影响任何功能】
        for (Cart cart : cartList) {
            Product p = productService.getById(cart.getProductId());
            if (p != null) {
                cart.setProduct(p);
            }
        }

        return Result.success(cartList);
    }

    @Override
    public Result<?> deleteCart(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }
}