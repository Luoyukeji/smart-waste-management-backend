package com.smartwaste.alert.enums;

/**
 * 告警状态枚举
 */
public enum AlertStatus {
    /**
     * 未处理
     */
    UNPROCESSED(0, "未处理"),
    
    /**
     * 处理中
     */
    PROCESSING(1, "处理中"),
    
    /**
     * 已解决
     */
    RESOLVED(2, "已解决"),
    
    /**
     * 已关闭
     */
    CLOSED(3, "已关闭");
    
    private final int code;
    private final String desc;
    
    AlertStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getDesc() {
        return desc;
    }
    
    public static AlertStatus getByCode(int code) {
        for (AlertStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        return null;
    }
}