package com.secondhand.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("product")
public class Product {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long merchantId; // 商家id
    private String shopName; // 店铺名称
    private String productName; // 商品名
    private String category; // 类别
    private BigDecimal originalPrice; // 原价
    private BigDecimal discountPrice; // 折扣价/售价
    private String size; // 尺寸
    private String images; // 多张图片逗号分隔
    private String description; // 使用说明
    private Integer bargain; // 0不议价 1可议价
    private Integer stock; // 库存
    private String usedDegree; // 全新、九成新、八成新
    private Integer status; // 0待审核 1已发布 2已下架 3锁定 4交易完成 5退货
    private Integer sales; // 销量
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    @TableField(exist = false)
    private Double avgProductScore;

    @TableField(exist = false)
    private Double avgServiceScore;
}