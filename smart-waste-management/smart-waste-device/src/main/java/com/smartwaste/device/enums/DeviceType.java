package com.smartwaste.device.enums;

/**
 * 设备类型枚举
 */
public enum DeviceType {
    
    /**
     * 称重设备
     */
    SCALE(1, "称重设备"),
    
    /**
     * 摄像头设备
     */
    CAMERA(2, "摄像头设备"),
    
    /**
     * 传感器设备
     */
    SENSOR(3, "传感器设备"),
    
    /**
     * 显示屏设备
     */
    DISPLAY(4, "显示屏设备"),
    
    /**
     * 控制器设备
     */
    CONTROLLER(5, "控制器设备");
    
    private final Integer code;
    private final String description;
    
    DeviceType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * 根据code获取枚举
     */
    public static DeviceType getByCode(Integer code) {
        for (DeviceType deviceType : DeviceType.values()) {
            if (deviceType.getCode().equals(code)) {
                return deviceType;
            }
        }
        return null;
    }
}