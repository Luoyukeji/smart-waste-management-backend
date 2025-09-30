package com.smartwaste.device.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.smartwaste.device.enums.DeviceType;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 设备实体类
 */
@Data
@TableName("smart_waste_device")
public class Device {
    
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 站点ID
     */
    private Long stationId;
    
    /**
     * 设备类型
     */
    private DeviceType deviceType;
    
    /**
     * 设备编码
     */
    private String deviceCode;
    
    /**
     * 设备状态：0-离线，1-在线，2-故障
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    /**
     * 逻辑删除：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
}