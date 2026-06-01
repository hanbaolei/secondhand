package com.secondhand.controller;

import com.secondhand.service.CommentService;
import com.secondhand.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/comment")  // 这里必须加 /api ！！！
@CrossOrigin
public class CommentController {

    @Resource
    private CommentService commentService;

    @PostMapping("/add")
    public Result<?> add(@RequestParam Long orderId,
                         @RequestParam Integer productScore,
                         @RequestParam Integer serviceScore,
                         @RequestParam String content) {
        return commentService.addComment(orderId, productScore, serviceScore, content);
    }

    @GetMapping("/list")
    public Result<?> list(@RequestParam Long productId) {
        return commentService.getCommentList(productId);
    }
}