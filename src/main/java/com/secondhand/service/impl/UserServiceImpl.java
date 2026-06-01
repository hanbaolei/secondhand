package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.User;
import com.secondhand.entity.VerifyCode;
import com.secondhand.mapper.UserMapper;
import com.secondhand.mapper.VerifyCodeMapper;
import com.secondhand.service.UserService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Resource
    private VerifyCodeMapper verifyCodeMapper;

    @Override
    public Result<User> login(String username, String password, String code) {
        // 校验验证码
        LambdaQueryWrapper<VerifyCode> vWrapper = new LambdaQueryWrapper<>();
        vWrapper.eq(VerifyCode::getCode, code).last("limit 1");
        VerifyCode vc = verifyCodeMapper.selectOne(vWrapper);
        if (vc == null) return Result.error("验证码错误");

        // 校验用户
        LambdaQueryWrapper<User> uWrapper = new LambdaQueryWrapper<>();
        uWrapper.eq(User::getUsername, username).eq(User::getPassword, password);
        User user = getOne(uWrapper);
        if (user == null) return Result.error("账号或密码错误");
        if (user.getStatus() != 1) return Result.error("账号未审核通过");
        return Result.success(user);
    }

    @Override
    public Result<User> register(User user) {
        user.setStatus(0);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        save(user);
        return Result.success(user);
    }

    @Override
    public Result<?> auditUser(Long userId, Integer status) {
        User user = getById(userId);
        if (user == null) return Result.error("用户不存在");
        user.setStatus(status);
        updateById(user);
        return Result.success();
    }
}