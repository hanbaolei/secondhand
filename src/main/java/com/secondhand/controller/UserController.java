package com.secondhand.controller;

import com.secondhand.entity.User;
import com.secondhand.service.UserService;
import com.secondhand.util.Result;
import com.secondhand.util.VerifyCodeUtil;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Resource
    private UserService userService;

    @Resource
    private VerifyCodeUtil verifyCodeUtil;

    // 获取图片验证码
    @GetMapping("/code")
    public void getCode(HttpServletResponse response) {
        verifyCodeUtil.generateCode(response);
    }

    // 用户登录
    @PostMapping("/login")
    public Result<User> login(@RequestParam String username,
                              @RequestParam String password,
                              @RequestParam String code) {
        return userService.login(username, password, code);
    }

    // 用户注册
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        return userService.register(user);
    }

    // 管理员审核用户
    @PostMapping("/audit")
    public Result<?> auditUser(@RequestParam Long userId, @RequestParam Integer status) {
        return userService.auditUser(userId, status);
    }
}