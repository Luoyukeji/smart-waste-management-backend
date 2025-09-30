package com.smartwaste.alert.controller;

import com.smartwaste.alert.entity.Alert;
import com.smartwaste.alert.enums.AlertStatus;
import com.smartwaste.alert.service.AlertService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * 告警服务测试控制器
 * 用于验证所有接口功能
 */
@RestController
@RequestMapping("/alerts/test")
public class AlertTestController {

    private static final Logger log = LoggerFactory.getLogger(AlertTestController.class);

    @Autowired
    private AlertService alertService;

    /**
     * 测试创建告警
     * POST /alerts/test/create
     */
    @PostMapping("/create")
    public Map<String, Object> testCreateAlert() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Alert alert = new Alert();
            alert.setUserId(1L);
            alert.setAlertType("设备故障");
            alert.setAlertLevel("高");
            alert.setDescription("测试告警描述");
            
            Alert createdAlert = alertService.createAlert(alert);
            
            result.put("success", true);
            result.put("message", "创建告警测试成功");
            result.put("alert", createdAlert);
            log.info("创建告警测试成功，告警ID：{}", createdAlert.getId());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "创建告警测试失败：" + e.getMessage());
            log.error("创建告警测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试查询告警详情
     * GET /alerts/test/detail/{id}
     */
    @GetMapping("/detail/{id}")
    public Map<String, Object> testGetAlertDetail(@PathVariable("id") Long alertId) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Alert alert = alertService.getAlertById(alertId);
            
            result.put("success", true);
            result.put("message", "查询告警详情测试成功");
            result.put("alert", alert);
            log.info("查询告警详情测试成功，告警ID：{}", alertId);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询告警详情测试失败：" + e.getMessage());
            log.error("查询告警详情测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试更新告警状态
     * PUT /alerts/test/status/{id}
     */
    @PutMapping("/status/{id}")
    public Map<String, Object> testUpdateAlertStatus(@PathVariable("id") Long alertId, 
                                                   @RequestParam AlertStatus status) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            boolean success = alertService.updateAlertStatus(alertId, status);
            
            result.put("success", success);
            result.put("message", success ? "更新告警状态测试成功" : "更新告警状态测试失败");
            log.info("更新告警状态测试，告警ID：{}，状态：{}，结果：{}", alertId, status.getDesc(), success);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新告警状态测试失败：" + e.getMessage());
            log.error("更新告警状态测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试获取告警统计
     * GET /alerts/test/statistics
     */
    @GetMapping("/statistics")
    public Map<String, Object> testGetStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Map<String, Object> statistics = alertService.getAlertStatistics();
            
            result.put("success", true);
            result.put("message", "获取告警统计测试成功");
            result.put("statistics", statistics);
            log.info("获取告警统计测试成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取告警统计测试失败：" + e.getMessage());
            log.error("获取告警统计测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试根据状态查询告警
     * GET /alerts/test/status/{status}
     */
    @GetMapping("/status/{status}")
    public Map<String, Object> testGetAlertsByStatus(@PathVariable("status") AlertStatus status) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Alert> alerts = alertService.getAlertsByStatus(status);
            
            result.put("success", true);
            result.put("message", "根据状态查询告警测试成功");
            result.put("alerts", alerts);
            result.put("count", alerts.size());
            log.info("根据状态查询告警测试成功，状态：{}，数量：{}", status.getDesc(), alerts.size());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "根据状态查询告警测试失败：" + e.getMessage());
            log.error("根据状态查询告警测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试查询告警列表
     * GET /alerts/test/list
     */
    @GetMapping("/list")
    public Map<String, Object> testGetAlertList(@RequestParam(required = false) Long userId,
                                               @RequestParam(defaultValue = "1") Integer page,
                                               @RequestParam(defaultValue = "10") Integer size) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Page<Alert> pageResult = alertService.getAlertList(userId, page, size);
            
            // 将Page对象转换为Map格式返回
            Map<String, Object> pageMap = new HashMap<>();
            pageMap.put("records", pageResult.getRecords());
            pageMap.put("total", pageResult.getTotal());
            pageMap.put("size", pageResult.getSize());
            pageMap.put("current", pageResult.getCurrent());
            pageMap.put("pages", pageResult.getPages());
            
            result.put("success", true);
            result.put("message", "查询告警列表测试成功");
            result.put("page", pageMap);
            log.info("查询告警列表测试成功，用户ID：{}，页码：{}，每页大小：{}", userId, page, size);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询告警列表测试失败：" + e.getMessage());
            log.error("查询告警列表测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 完整测试流程
     * GET /alerts/test/full
     */
    @GetMapping("/full")
    public Map<String, Object> testFullWorkflow() {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> steps = new HashMap<>();
        
        try {
            // 步骤1：创建告警
            log.info("开始完整测试流程 - 步骤1：创建告警");
            Alert alert = new Alert();
            alert.setUserId(100L);
            alert.setAlertType("设备故障");
            alert.setAlertLevel("高");
            alert.setDescription("完整测试流程告警");
            
            Alert createdAlert = alertService.createAlert(alert);
            steps.put("createAlert", "成功 - 告警ID: " + createdAlert.getId());
            
            // 步骤2：查询告警详情
            log.info("步骤2：查询告警详情");
            Alert detail = alertService.getAlertById(createdAlert.getId());
            steps.put("getAlertDetail", "成功 - 告警状态: " + detail.getStatus().getDesc());
            
            // 步骤3：更新告警状态为已处理
            log.info("步骤3：更新告警状态为已处理");
            boolean updateSuccess = alertService.updateAlertStatus(createdAlert.getId(), AlertStatus.PROCESSING);
            steps.put("updateAlertStatus", updateSuccess ? "成功" : "失败");
            
            // 步骤4：获取告警统计
            log.info("步骤4：获取告警统计");
            Map<String, Object> statistics = alertService.getAlertStatistics();
            steps.put("getStatistics", "成功 - 总告警数: " + statistics.get("totalAlerts"));
            
            // 步骤5：根据状态查询告警
            log.info("步骤5：根据状态查询告警");
            List<Alert> processingAlerts = alertService.getAlertsByStatus(AlertStatus.PROCESSING);
            steps.put("getAlertsByStatus", "成功 - 处理中告警数: " + processingAlerts.size());
            
            result.put("success", true);
            result.put("message", "完整测试流程执行成功");
            result.put("steps", steps);
            log.info("完整测试流程执行成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "完整测试流程执行失败：" + e.getMessage());
            result.put("steps", steps);
            log.error("完整测试流程执行失败：{}", e.getMessage());
        }
        
        return result;
    }
}