package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.Cart;
import com.secondhand.util.Result;

public interface CartService extends IService<Cart> {
    Result<?> addCart(Long userId, Long productId);
    Result<?> getCartList(Long userId);
    Result<?> deleteCart(Long id);
}