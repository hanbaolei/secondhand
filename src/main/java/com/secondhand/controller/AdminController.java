package com.secondhand.controller;

import com.secondhand.service.AdminService;
import com.secondhand.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Resource
    private AdminService adminService;

    @GetMapping("/userList")
    public Result<?> userList() {
        return adminService.getAllUsers();
    }

    @GetMapping("/productList")
    public Result<?> productList() {
        return adminService.getAllProducts();
    }

    @PostMapping("/setMerchantLevel")
    public Result<?> setLevel(@RequestParam Long userId, @RequestParam Integer level) {
        return adminService.setMerchantLevel(userId, level);
    }

    // 新增：获取商家下拉数据
    @GetMapping("/merchantList")
    public Result<?> merchantList() {
        return adminService.getMerchants();
    }

    @PostMapping("/userAudit")
    public Result<?> userAudit(@RequestParam Long userId, @RequestParam Integer status) {
        return adminService.auditUser(userId, status);
    }

    @PostMapping("/productAudit")
    public Result<?> productAudit(@RequestParam Long id, @RequestParam Integer status) {
        return adminService.auditProduct(id, status);
    }
}
