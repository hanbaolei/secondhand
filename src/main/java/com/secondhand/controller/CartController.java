package com.secondhand.controller;

import com.secondhand.service.CartService;
import com.secondhand.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    @Resource
    private CartService cartService;

    @PostMapping("/add")
    public Result<?> add(@RequestParam Long userId, @RequestParam Long productId) {
        return cartService.addCart(userId, productId);
    }

    @GetMapping("/list")
    public Result<?> list(@RequestParam Long userId) {
        return cartService.getCartList(userId);
    }

    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        return cartService.deleteCart(id);
    }
}