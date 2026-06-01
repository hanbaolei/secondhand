package com.secondhand.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("comment")
public class Comment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private Long productId;
    private Long userId; // 评价人
    private Long merchantId; // 被评价商家
    private Integer productScore; // 商品星级1-5
    private Integer serviceScore; // 服务星级1-5
    private String content; // 评价内容
    private Integer type; // 0用户评商品 1商家评用户
    private LocalDateTime createTime;
}