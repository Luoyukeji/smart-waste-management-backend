package com.smartwaste.alert.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.alert.entity.Alert;
import com.smartwaste.alert.enums.AlertStatus;
import com.smartwaste.alert.service.AlertService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 告警控制器
 */
@RestController
@RequestMapping("/alerts")
public class AlertController {
    
    private static final Logger log = LoggerFactory.getLogger(AlertController.class);

    @Autowired
    private AlertService alertService;

    /**
     * 创建告警
     * POST /alerts
     */
    @PostMapping
    public Alert createAlert(@RequestBody Alert alert) {
        log.info("创建告警请求，告警类型：{}，告警级别：{}", 
                alert.getAlertType(), alert.getAlertLevel());
        return alertService.createAlert(alert);
    }

    /**
     * 查询告警列表
     * GET /alerts
     */
    @GetMapping
    public Page<Alert> getAlertList(@RequestParam(required = false) Long userId,
                                    @RequestParam(defaultValue = "1") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        log.info("查询告警列表，用户ID：{}，页码：{}，每页大小：{}", userId, page, size);
        return alertService.getAlertList(userId, page, size);
    }

    /**
     * 获取所有告警（简单查询）
     * GET /alerts/all
     */
    @GetMapping("/all")
    public List<Alert> getAllAlerts() {
        log.info("查询所有告警");
        return alertService.getAllAlerts();
    }

    /**
     * 查询告警详情
     * GET /alerts/{id}
     */
    @GetMapping("/{id}")
    public Alert getAlertById(@PathVariable("id") Long alertId) {
        log.info("查询告警详情，告警ID：{}", alertId);
        return alertService.getAlertById(alertId);
    }

    /**
     * 更新告警状态
     * PUT /alerts/{id}/status
     */
    @PutMapping("/{id}/status")
    public Map<String, Object> updateAlertStatus(@PathVariable("id") Long alertId, 
                                               @RequestParam AlertStatus status) {
        log.info("更新告警状态，告警ID：{}，新状态：{}", alertId, status.getDesc());
        boolean success = alertService.updateAlertStatus(alertId, status);
        
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("success", success);
        result.put("message", success ? "状态更新成功" : "状态更新失败");
        
        return result;
    }

    /**
     * 获取告警统计信息
     * GET /alerts/statistics
     */
    @GetMapping("/statistics")
    public Map<String, Object> getAlertStatistics() {
        log.info("获取告警统计信息");
        return alertService.getAlertStatistics();
    }

    /**
     * 根据状态查询告警
     * GET /alerts/status/{status}
     */
    @GetMapping("/status/{status}")
    public List<Alert> getAlertsByStatus(@PathVariable("status") AlertStatus status) {
        log.info("根据状态查询告警，状态：{}", status.getDesc());
        return alertService.getAlertsByStatus(status);
    }
}