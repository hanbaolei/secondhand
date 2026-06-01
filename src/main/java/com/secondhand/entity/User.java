package com.secondhand.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String phone;
    private String email;
    private String city;
    private Integer gender; // 0-未知 1-男 2-女
    private String bankAccount; // 16位银行卡号
    private Integer role; // 0普通用户 1商家 2管理员
    private Integer status; // 0待审核 1审核通过 2驳回
    private String businessLicense; // 商家营业执照图片
    private String idCard; // 商家身份证图片
    private Integer merchantLevel; // 商家等级1~5
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}