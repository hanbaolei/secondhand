package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Product;
import com.secondhand.entity.User;
import com.secondhand.mapper.UserMapper;
import com.secondhand.service.AdminService;
import com.secondhand.service.ProductService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AdminServiceImpl extends ServiceImpl<UserMapper, User> implements AdminService {

    @Resource
    private ProductService productService;

    // 只查【待审核用户】用于用户审核列表
    @Override
    public Result<?> getAllUsers() {
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(User::getStatus, 0);
        return Result.success(list(wrapper));
    }

    // 只查【待审核商品】用于商品审核列表
    @Override
    public Result<?> getAllProducts() {
        LambdaQueryWrapper<Product> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Product::getStatus, 0);
        return Result.success(productService.list(wrapper));
    }

    // 设置商家等级
    @Override
    public Result<?> setMerchantLevel(Long userId, Integer level) {
        User user = getById(userId);
        if(user==null || user.getRole()!=1) return Result.error("非商家用户");
        user.setMerchantLevel(level);
        updateById(user);
        return Result.success("商家等级设置成功");
    }

    // 【新增】获取所有已审核通过的商家，给下拉框用
    @Override
    public Result<?> getMerchants() {
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(User::getRole, 1)      // 商家
                .eq(User::getStatus, 1);  // 已审核通过
        return Result.success(list(wrapper));
    }

    public Result<?> auditUser(Long userId, Integer status) {
        User user = getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setStatus(status);
        updateById(user);
        return Result.success("用户审核成功");
    }


    public Result<?> auditProduct(Long id, Integer status) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error("商品不存在");
        }
        product.setStatus(status);

        productService.updateById(product);
        return Result.success("商品审核成功");
    }
}