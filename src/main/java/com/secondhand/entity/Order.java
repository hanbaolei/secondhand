package com.secondhand.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("orders")
public class Order {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private Long userId;
    private Long merchantId;   // ✅ 保留！
    private Long productId;
    private BigDecimal price;
    private BigDecimal totalPrice;
    private Integer status;
    private Integer refundStatus;
    private LocalDateTime createTime;
    private LocalDateTime payTime;
    private LocalDateTime receiveTime;
    private LocalDateTime refundTime;
}