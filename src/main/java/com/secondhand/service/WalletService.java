package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.Wallet;
import com.secondhand.util.Result;
import java.math.BigDecimal;

public interface WalletService extends IService<Wallet> {
    Result<?> getWalletInfo(Long userId);
    Result<?> recharge(Long userId, BigDecimal money);
    // 消费扣钱、增加积分
    Result<?> pay(Long userId, BigDecimal amount);
}