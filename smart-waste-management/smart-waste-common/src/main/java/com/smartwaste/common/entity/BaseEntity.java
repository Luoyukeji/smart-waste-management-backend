package com.smartwaste.common.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 基础实体类
 */
@Data
public class BaseEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 创建者ID
     */
    private Long createBy;
    
    /**
     * 更新者ID
     */
    private Long updateBy;
    
    /**
     * 逻辑删除标志（0-正常，1-删除）
     */
    private Integer deleted;
    
    public BaseEntity() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
        this.deleted = 0;
    }
    
    /**
     * 设置更新时间为当前时间
     */
    public void setUpdateTimeNow() {
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 逻辑删除
     */
    public void logicDelete() {
        this.deleted = 1;
        this.setUpdateTimeNow();
    }
    
    /**
     * 判断是否已逻辑删除
     */
    public boolean isDeleted() {
        return this.deleted != null && this.deleted == 1;
    }
}