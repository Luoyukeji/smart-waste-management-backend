package com.smartwaste.order.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.order.entity.RecycleOrder;
import com.smartwaste.order.enums.OrderStatus;
import com.smartwaste.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 订单控制器
 */
@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建订单
     * POST /orders
     */
    @PostMapping
    public RecycleOrder createOrder(@RequestBody RecycleOrder order) {
        log.info("创建订单请求，用户ID：{}，回收站ID：{}，重量：{}", 
                order.getUserId(), order.getStationId(), order.getWeight());
        return orderService.createOrder(order);
    }

    /**
     * 查询订单列表
     * GET /orders
     */
    @GetMapping
    public Page<RecycleOrder> getOrderList(@RequestParam(required = false) Long userId,
                                          @RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size) {
        log.info("查询订单列表，用户ID：{}，页码：{}，每页大小：{}", userId, page, size);
        return orderService.getOrderList(userId, page, size);
    }

    /**
     * 获取所有订单（简单查询）
     * GET /orders/all
     */
    @GetMapping("/all")
    public List<RecycleOrder> getAllOrders() {
        log.info("查询所有订单");
        return orderService.getAllOrders();
    }

    /**
     * 查询订单详情
     * GET /orders/{id}
     */
    @GetMapping("/{id}")
    public RecycleOrder getOrderById(@PathVariable("id") Long orderId) {
        log.info("查询订单详情，订单ID：{}", orderId);
        return orderService.getOrderById(orderId);
    }

    /**
     * 更新订单状态
     * PUT /orders/{id}/status
     */
    @PutMapping("/{id}/status")
    public Map<String, Object> updateOrderStatus(@PathVariable("id") Long orderId, 
                                               @RequestParam OrderStatus status) {
        log.info("更新订单状态，订单ID：{}，新状态：{}", orderId, status.getDesc());
        boolean success = orderService.updateOrderStatus(orderId, status);
        
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("success", success);
        result.put("message", success ? "状态更新成功" : "状态更新失败");
        
        return result;
    }

    /**
     * 获取订单统计信息
     * GET /orders/statistics
     */
    @GetMapping("/statistics")
    public Map<String, Object> getOrderStatistics() {
        log.info("获取订单统计信息");
        return orderService.getOrderStatistics();
    }

    /**
     * 根据状态查询订单
     * GET /orders/status/{status}
     */
    @GetMapping("/status/{status}")
    public List<RecycleOrder> getOrdersByStatus(@PathVariable("status") OrderStatus status) {
        log.info("根据状态查询订单，状态：{}", status.getDesc());
        return orderService.getOrdersByStatus(status);
    }
}