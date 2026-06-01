package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.User;
import com.secondhand.util.Result;

public interface AdminService extends IService<User> {
    Result<?> getAllUsers();
    Result<?> getAllProducts();
    Result<?> setMerchantLevel(Long userId, Integer level);
    // 新增：获取所有已通过的商家
    Result<?> getMerchants();
    Result<?> auditUser(Long userId, Integer status);
    Result<?> auditProduct(Long id, Integer status);
}