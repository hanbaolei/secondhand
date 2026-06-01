package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.User;
import com.secondhand.util.Result;

public interface UserService extends IService<User> {
    Result<User> login(String username, String password, String code);
    Result<User> register(User user);
    Result<?> auditUser(Long userId, Integer status);
}