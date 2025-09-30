package com.smartwaste.order.controller;

import com.smartwaste.order.entity.RecycleOrder;
import com.smartwaste.order.enums.OrderStatus;
import com.smartwaste.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * 订单服务测试控制器
 * 用于验证所有接口功能
 */
@Slf4j
@RestController
@RequestMapping("/orders/test")
public class OrderTestController {

    @Autowired
    private OrderService orderService;

    /**
     * 测试创建订单
     * POST /orders/test/create
     */
    @PostMapping("/create")
    public Map<String, Object> testCreateOrder() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            RecycleOrder order = new RecycleOrder();
            order.setUserId(1L);
            order.setStationId(1L);
            order.setWeight(5.5);
            
            RecycleOrder createdOrder = orderService.createOrder(order);
            
            result.put("success", true);
            result.put("message", "创建订单测试成功");
            result.put("order", createdOrder);
            log.info("创建订单测试成功，订单ID：{}", createdOrder.getId());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "创建订单测试失败：" + e.getMessage());
            log.error("创建订单测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试查询订单详情
     * GET /orders/test/detail/{id}
     */
    @GetMapping("/detail/{id}")
    public Map<String, Object> testGetOrderDetail(@PathVariable("id") Long orderId) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            RecycleOrder order = orderService.getOrderById(orderId);
            
            result.put("success", true);
            result.put("message", "查询订单详情测试成功");
            result.put("order", order);
            log.info("查询订单详情测试成功，订单ID：{}", orderId);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询订单详情测试失败：" + e.getMessage());
            log.error("查询订单详情测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试更新订单状态
     * PUT /orders/test/status/{id}
     */
    @PutMapping("/status/{id}")
    public Map<String, Object> testUpdateOrderStatus(@PathVariable("id") Long orderId, 
                                                   @RequestParam OrderStatus status) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            boolean success = orderService.updateOrderStatus(orderId, status);
            
            result.put("success", success);
            result.put("message", success ? "更新订单状态测试成功" : "更新订单状态测试失败");
            log.info("更新订单状态测试，订单ID：{}，状态：{}，结果：{}", orderId, status.getDesc(), success);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新订单状态测试失败：" + e.getMessage());
            log.error("更新订单状态测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试获取订单统计
     * GET /orders/test/statistics
     */
    @GetMapping("/statistics")
    public Map<String, Object> testGetStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Map<String, Object> statistics = orderService.getOrderStatistics();
            
            result.put("success", true);
            result.put("message", "获取订单统计测试成功");
            result.put("statistics", statistics);
            log.info("获取订单统计测试成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取订单统计测试失败：" + e.getMessage());
            log.error("获取订单统计测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试根据状态查询订单
     * GET /orders/test/status/{status}
     */
    @GetMapping("/status/{status}")
    public Map<String, Object> testGetOrdersByStatus(@PathVariable("status") OrderStatus status) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<RecycleOrder> orders = orderService.getOrdersByStatus(status);
            
            result.put("success", true);
            result.put("message", "根据状态查询订单测试成功");
            result.put("orders", orders);
            result.put("count", orders.size());
            log.info("根据状态查询订单测试成功，状态：{}，数量：{}", status.getDesc(), orders.size());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "根据状态查询订单测试失败：" + e.getMessage());
            log.error("根据状态查询订单测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 测试查询订单列表
     * GET /orders/test/list
     */
    @GetMapping("/list")
    public Map<String, Object> testGetOrderList(@RequestParam(required = false) Long userId,
                                               @RequestParam(defaultValue = "1") Integer page,
                                               @RequestParam(defaultValue = "10") Integer size) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Page<RecycleOrder> pageResult = orderService.getOrderList(userId, page, size);
            
            // 将Page对象转换为Map格式返回
            Map<String, Object> pageMap = new HashMap<>();
            pageMap.put("records", pageResult.getRecords());
            pageMap.put("total", pageResult.getTotal());
            pageMap.put("size", pageResult.getSize());
            pageMap.put("current", pageResult.getCurrent());
            pageMap.put("pages", pageResult.getPages());
            
            result.put("success", true);
            result.put("message", "查询订单列表测试成功");
            result.put("page", pageMap);
            log.info("查询订单列表测试成功，用户ID：{}，页码：{}，每页大小：{}", userId, page, size);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询订单列表测试失败：" + e.getMessage());
            log.error("查询订单列表测试失败：{}", e.getMessage());
        }
        
        return result;
    }

    /**
     * 完整测试流程
     * GET /orders/test/full
     */
    @GetMapping("/full")
    public Map<String, Object> testFullWorkflow() {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> steps = new HashMap<>();
        
        try {
            // 步骤1：创建订单
            log.info("开始完整测试流程 - 步骤1：创建订单");
            RecycleOrder order = new RecycleOrder();
            order.setUserId(100L);
            order.setStationId(1L);
            order.setWeight(8.5);
            
            RecycleOrder createdOrder = orderService.createOrder(order);
            steps.put("createOrder", "成功 - 订单ID: " + createdOrder.getId());
            
            // 步骤2：查询订单详情
            log.info("步骤2：查询订单详情");
            RecycleOrder detail = orderService.getOrderById(createdOrder.getId());
            steps.put("getOrderDetail", "成功 - 订单状态: " + detail.getStatus().getDesc());
            
            // 步骤3：更新订单状态为已完成
            log.info("步骤3：更新订单状态为已完成");
            boolean updateSuccess = orderService.updateOrderStatus(createdOrder.getId(), OrderStatus.COMPLETED);
            steps.put("updateOrderStatus", updateSuccess ? "成功" : "失败");
            
            // 步骤4：获取订单统计
            log.info("步骤4：获取订单统计");
            Map<String, Object> statistics = orderService.getOrderStatistics();
            steps.put("getStatistics", "成功 - 总订单数: " + statistics.get("totalOrders"));
            
            // 步骤5：根据状态查询订单
            log.info("步骤5：根据状态查询订单");
            List<RecycleOrder> completedOrders = orderService.getOrdersByStatus(OrderStatus.COMPLETED);
            steps.put("getOrdersByStatus", "成功 - 已完成订单数: " + completedOrders.size());
            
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