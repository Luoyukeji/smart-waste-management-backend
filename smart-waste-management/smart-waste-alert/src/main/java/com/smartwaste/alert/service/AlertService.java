package com.smartwaste.alert.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.alert.entity.Alert;
import com.smartwaste.alert.enums.AlertStatus;
import java.util.List;
import java.util.Map;

/**
 * 告警服务接口
 */
public interface AlertService {
    
    /**
     * 创建告警
     * @param alert 告警信息
     * @return 创建的告警
     */
    Alert createAlert(Alert alert);
    
    /**
     * 查询告警列表
     * @param userId 用户ID（可选）
     * @param page 页码
     * @param size 每页大小
     * @return 分页告警列表
     */
    Page<Alert> getAlertList(Long userId, Integer page, Integer size);
    
    /**
     * 获取所有告警
     * @return 告警列表
     */
    List<Alert> getAllAlerts();
    
    /**
     * 根据ID查询告警详情
     * @param alertId 告警ID
     * @return 告警详情
     */
    Alert getAlertById(Long alertId);
    
    /**
     * 更新告警状态
     * @param alertId 告警ID
     * @param status 新状态
     * @return 是否成功
     */
    boolean updateAlertStatus(Long alertId, AlertStatus status);
    
    /**
     * 获取告警统计信息
     * @return 统计信息
     */
    Map<String, Object> getAlertStatistics();
    
    /**
     * 根据状态查询告警
     * @param status 告警状态
     * @return 告警列表
     */
    List<Alert> getAlertsByStatus(AlertStatus status);
}