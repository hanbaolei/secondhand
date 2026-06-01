package com.secondhand.controller;

import com.secondhand.service.OrderService;
import com.secondhand.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/order")
@CrossOrigin
public class OrderController {

    @Resource
    private OrderService orderService;

    // 一键下单
    @PostMapping("/create")
    public Result<?> create(@RequestParam Long userId) {
        return orderService.createOrder(userId);
    }

    // 我的订单
    @GetMapping("/list")
    public Result<?> list(@RequestParam Long userId) {
        return orderService.getOrderList(userId);
    }

    // 申请退货
    @PostMapping("/refund")
    public Result<?> refund(@RequestParam Long orderId) {
        return orderService.applyRefund(orderId);
    }

    // 商家审核退货
    @PostMapping("/auditRefund")
    public Result<?> auditRefund(@RequestParam Long orderId, @RequestParam Integer status) {
        return orderService.auditRefund(orderId, status);
    }

    // 支付
    @PostMapping("/pay")
    public Result<?> pay(@RequestParam Long orderId) {
        return orderService.payOrder(orderId);
    }
}