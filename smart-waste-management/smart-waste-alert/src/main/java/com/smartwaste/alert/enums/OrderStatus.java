package com.smartwaste.alert.enums;

/**
 * 订单状态枚举
 */
public enum OrderStatus {
    /**
     * 待处理
     */
    PENDING(0, "待处理"),
    
    /**
     * 已完成
     */
    COMPLETED(1, "已完成"),
    
    /**
     * 已取消
     */
    CANCELLED(2, "已取消");
    
    private final int code;
    private final String desc;
    
    OrderStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getDesc() {
        return desc;
    }
    
    public static OrderStatus getByCode(int code) {
        for (OrderStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        return null;
    }
}