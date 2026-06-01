package com.secondhand.enums;

public enum RefundStatusEnum {
    NO_REFUND(0, "未申请退款"),
    APPLY(1, "用户申请退货"),
    AGREE(2, "商家同意退货"),
    REFUSE(3, "商家拒绝退货"),
    USER_SEND(4, "用户已寄回商品"),
    MERCHANT_RECEIVE(5, "商家已收到退货"),
    REFUND_OK(6, "退款完成");

    private final Integer code;
    private final String desc;

    RefundStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}