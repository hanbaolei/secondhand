package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.Comment;
import com.secondhand.util.Result;

public interface CommentService extends IService<Comment> {
    Result<?> addComment(Long orderId, Integer productScore, Integer serviceScore, String content);
    Result<?> getCommentList(Long productId);
}