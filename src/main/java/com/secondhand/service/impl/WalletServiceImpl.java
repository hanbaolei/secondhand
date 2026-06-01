package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Wallet;
import com.secondhand.mapper.WalletMapper;
import com.secondhand.service.WalletService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class WalletServiceImpl extends ServiceImpl<WalletMapper, Wallet> implements WalletService {

    @Override
    public Result<?> getWalletInfo(Long userId) {
        LambdaQueryWrapper<Wallet> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Wallet::getUserId, userId);
        Wallet wallet = getOne(wrapper);
        if(wallet==null){
            wallet = new Wallet();
            wallet.setUserId(userId);
            wallet.setBalance(BigDecimal.ZERO);
            wallet.setPoints(0);
            save(wallet);
        }
        return Result.success(wallet);
    }

    @Override
    public Result<?> recharge(Long userId, BigDecimal money) {
        LambdaQueryWrapper<Wallet> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Wallet::getUserId, userId);
        Wallet wallet = getOne(wrapper);
        if(wallet==null){
            wallet = new Wallet();
            wallet.setUserId(userId);
            wallet.setBalance(money);
            wallet.setPoints(0);
            save(wallet);
        }else{
            wallet.setBalance(wallet.getBalance().add(money));
            updateById(wallet);
        }
        return Result.success("充值成功");
    }

    @Override
    public Result<?> pay(Long userId, BigDecimal amount) {
        LambdaQueryWrapper<Wallet> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Wallet::getUserId, userId);
        Wallet wallet = getOne(wrapper);
        if(wallet==null || wallet.getBalance().compareTo(amount)<0){
            return Result.error("余额不足");
        }
        // 扣钱
        wallet.setBalance(wallet.getBalance().subtract(amount));
        // 1元=1积分
        wallet.setPoints(wallet.getPoints() + amount.intValue());
        updateById(wallet);
        return Result.success();
    }
}