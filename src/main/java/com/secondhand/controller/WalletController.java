package com.secondhand.controller;

import com.secondhand.service.WalletService;
import com.secondhand.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;

@RestController
@RequestMapping("/wallet")
@CrossOrigin
public class WalletController {

    @Resource
    private WalletService walletService;
    //余额
    @GetMapping("/info")
    public Result<?> info(@RequestParam Long userId) {
        return walletService.getWalletInfo(userId);
    }

    // 管理员充值
    @PostMapping("/recharge")
    public Result<?> recharge(@RequestParam Long userId, @RequestParam BigDecimal money) {
        return walletService.recharge(userId, money);
    }
}