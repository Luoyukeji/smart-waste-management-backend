package com.smartwaste.order.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.smartwaste.order.enums.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 回收订单实体
 */
@Data
@TableName("recycle_order")
public class RecycleOrder {
    
    /**
     * 订单ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 回收站ID
     */
    private Long stationId;
    
    /**
     * 回收重量（单位：kg）
     */
    private Double weight;
    
    /**
     * 获得积分
     */
    private Integer points;
    
    /**
     * 订单状态
     */
    private OrderStatus status;
    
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
}