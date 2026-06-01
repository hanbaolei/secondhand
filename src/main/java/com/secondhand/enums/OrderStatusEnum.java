package com.secondhand.enums;

public enum OrderStatusEnum {
    WAIT_PAY(1, "待支付"),
    PAID(2, "已支付/待发货"),
    SHIPPED(3, "已发货/待收货"),
    FINISHED(4, "已完成"),
    CANCEL(5, "已取消"),
    REFUND_APPLY(6, "退货申请中"),
    RETURNED(7, "已退货"),
    REFUND_SUCCESS(8, "已退款");

    private final Integer code;
    private final String desc;

    OrderStatusEnum(Integer code, String desc) {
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