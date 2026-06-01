package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.Order;
import com.secondhand.util.Result;

public interface OrderService extends IService<Order> {
    Result<?> createOrder(Long userId);
    Result<?> getOrderList(Long userId);
    Result<?> applyRefund(Long orderId);
    Result<?> auditRefund(Long orderId, Integer status);
    Result<?> payOrder(Long orderId); // 新增
}