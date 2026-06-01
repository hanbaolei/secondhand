package com.secondhand.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Comment;
import com.secondhand.entity.Order;
import com.secondhand.enums.OrderStatusEnum;  // ←←← 就是这里！
import com.secondhand.mapper.CommentMapper;
import com.secondhand.mapper.OrderMapper;
import com.secondhand.service.CommentService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Resource
    private OrderMapper orderMapper;

    @Override
    public Result<?> addComment(Long orderId, Integer productScore, Integer serviceScore, String content) {
        // 1. 订单是否存在
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }

        // 2. 只有【已完成】订单才能评价
        if (!OrderStatusEnum.FINISHED.getCode().equals(order.getStatus())) {
            return Result.error("只有已完成的订单才能评价");
        }

        // 3. 校验是否已经评价过（一个订单只能评一次）
        boolean exists = lambdaQuery()
                .eq(Comment::getOrderId, orderId)
                .exists();
        if (exists) {
            return Result.error("该订单已评价，不可重复评价");
        }

        // 4. 评价分数必须 1-5 分
        if (productScore < 1 || productScore > 5) {
            return Result.error("商品评分必须在1-5之间");
        }
        if (serviceScore < 1 || serviceScore > 5) {
            return Result.error("服务评分必须在1-5之间");
        }

        // 5. 构建评价
        Comment comment = new Comment();
        comment.setOrderId(orderId);
        comment.setProductId(order.getProductId());
        comment.setUserId(order.getUserId());
        comment.setMerchantId(order.getMerchantId());
        comment.setProductScore(productScore);
        comment.setServiceScore(serviceScore);
        comment.setContent(content);
        comment.setType(0);  // 0=用户评价商品
        comment.setCreateTime(LocalDateTime.now());

        save(comment);
        return Result.success("评价成功");
    }

    @Override
    public Result<?> getCommentList(Long productId) {
        List<Comment> list = lambdaQuery()
                .eq(Comment::getProductId, productId)
                .orderByDesc(Comment::getCreateTime)  // 最新评价在前
                .list();
        return Result.success(list);
    }
}