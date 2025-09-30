package com.smartwaste.alert.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.alert.entity.Alert;
import com.smartwaste.alert.enums.AlertStatus;
import com.smartwaste.alert.feign.UserClient;
import com.smartwaste.alert.mapper.AlertMapper;
import com.smartwaste.alert.service.AlertService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 告警服务实现类
 */
@Service
public class AlertServiceImpl extends ServiceImpl<AlertMapper, Alert> implements AlertService {
    
    private static final Logger log = LoggerFactory.getLogger(AlertServiceImpl.class);

    @Autowired
    private UserClient userClient;

    @Override
    public Alert createAlert(Alert alert) {
        // 验证告警信息
        if (alert.getAlertType() == null) {
            throw new RuntimeException("告警类型不能为空");
        }
        
        if (alert.getAlertLevel() == null) {
            throw new RuntimeException("告警级别不能为空");
        }
        
        // 设置告警状态为未处理
        alert.setStatus(AlertStatus.UNPROCESSED);
        
        // 保存告警
        boolean success = save(alert);
        if (success) {
            log.info("创建告警成功，告警ID：{}，告警类型：{}，告警级别：{}", 
                    alert.getId(), alert.getAlertType(), alert.getAlertLevel());
            return alert;
        } else {
            log.error("创建告警失败，告警类型：{}，告警级别：{}", alert.getAlertType(), alert.getAlertLevel());
            throw new RuntimeException("创建告警失败");
        }
    }

    @Override
    public Page<Alert> getAlertList(Long userId, Integer page, Integer size) {
        // 设置分页参数
        Page<Alert> pageInfo = new Page<>(page == null ? 1 : page, size == null ? 10 : size);
        
        // 构建查询条件
        LambdaQueryWrapper<Alert> queryWrapper = new LambdaQueryWrapper<>();
        
        // 如果指定了用户ID，则按用户ID查询
        if (userId != null) {
            queryWrapper.eq(Alert::getUserId, userId);
        }
        
        // 按创建时间倒序排列
        queryWrapper.orderByDesc(Alert::getCreateTime);
        
        // 执行分页查询
        return page(pageInfo, queryWrapper);
    }

    @Override
    public List<Alert> getAllAlerts() {
        // 查询所有告警，按创建时间倒序排列
        LambdaQueryWrapper<Alert> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(Alert::getCreateTime);
        return list(queryWrapper);
    }

    @Override
    public Alert getAlertById(Long alertId) {
        if (alertId == null) {
            throw new RuntimeException("告警ID不能为空");
        }
        
        Alert alert = getById(alertId);
        if (alert == null) {
            log.warn("告警不存在，告警ID：{}", alertId);
            throw new RuntimeException("告警不存在，告警ID：" + alertId);
        }
        
        log.info("查询告警详情成功，告警ID：{}", alertId);
        return alert;
    }

    @Override
    public boolean updateAlertStatus(Long alertId, AlertStatus status) {
        if (alertId == null || status == null) {
            throw new RuntimeException("告警ID和状态不能为空");
        }
        
        // 检查告警是否存在
        Alert alert = getById(alertId);
        if (alert == null) {
            log.warn("告警不存在，无法更新状态，告警ID：{}", alertId);
            throw new RuntimeException("告警不存在，告警ID：" + alertId);
        }
        
        // 更新告警状态
        alert.setStatus(status);
        boolean success = updateById(alert);
        
        if (success) {
            log.info("更新告警状态成功，告警ID：{}，新状态：{}", alertId, status.getDesc());
        } else {
            log.error("更新告警状态失败，告警ID：{}，新状态：{}", alertId, status.getDesc());
        }
        
        return success;
    }

    @Override
    public Map<String, Object> getAlertStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        
        // 获取总告警数
        long totalAlerts = count();
        statistics.put("totalAlerts", totalAlerts);
        
        // 获取各状态告警数量
        LambdaQueryWrapper<Alert> queryWrapper = new LambdaQueryWrapper<>();
        
        queryWrapper.eq(Alert::getStatus, AlertStatus.UNPROCESSED);
        long unprocessedAlerts = count(queryWrapper);
        statistics.put("unprocessedAlerts", unprocessedAlerts);
        
        queryWrapper.clear();
        queryWrapper.eq(Alert::getStatus, AlertStatus.PROCESSING);
        long processingAlerts = count(queryWrapper);
        statistics.put("processingAlerts", processingAlerts);
        
        queryWrapper.clear();
        queryWrapper.eq(Alert::getStatus, AlertStatus.RESOLVED);
        long resolvedAlerts = count(queryWrapper);
        statistics.put("resolvedAlerts", resolvedAlerts);
        
        queryWrapper.clear();
        queryWrapper.eq(Alert::getStatus, AlertStatus.CLOSED);
        long closedAlerts = count(queryWrapper);
        statistics.put("closedAlerts", closedAlerts);
        
        log.info("获取告警统计信息成功，总告警数：{}，未处理：{}，处理中：{}，已解决：{}，已关闭：{}", 
                totalAlerts, unprocessedAlerts, processingAlerts, resolvedAlerts, closedAlerts);
        
        return statistics;
    }

    @Override
    public List<Alert> getAlertsByStatus(AlertStatus status) {
        if (status == null) {
            throw new RuntimeException("告警状态不能为空");
        }
        
        LambdaQueryWrapper<Alert> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Alert::getStatus, status);
        queryWrapper.orderByDesc(Alert::getCreateTime);
        
        List<Alert> alerts = list(queryWrapper);
        log.info("根据状态查询告警成功，状态：{}，数量：{}", status.getDesc(), alerts.size());
        
        return alerts;
    }
}