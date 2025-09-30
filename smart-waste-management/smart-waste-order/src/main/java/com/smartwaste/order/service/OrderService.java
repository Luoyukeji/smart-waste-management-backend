package com.smartwaste.order.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.order.entity.RecycleOrder;
import com.smartwaste.order.enums.OrderStatus;
import java.util.List;
import java.util.Map;

/**
 * 订单服务接口
 */
public interface OrderService {
    
    /**
     * 创建回收订单
     * @param order 订单信息
     * @return 创建的订单
     */
    RecycleOrder createOrder(RecycleOrder order);
    
    /**
     * 查询订单列表
     * @param userId 用户ID（可选）
     * @param page 页码
     * @param size 每页大小
     * @return 订单分页列表
     */
    Page<RecycleOrder> getOrderList(Long userId, Integer page, Integer size);
    
    /**
     * 获取所有订单列表（简单查询）
     * @return 订单列表
     */
    List<RecycleOrder> getAllOrders();
    
    /**
     * 根据ID查询订单详情
     * @param orderId 订单ID
     * @return 订单详情
     */
    RecycleOrder getOrderById(Long orderId);
    
    /**
     * 更新订单状态
     * @param orderId 订单ID
     * @param status 新状态
     * @return 是否更新成功
     */
    boolean updateOrderStatus(Long orderId, OrderStatus status);
    
    /**
     * 获取订单统计信息
     * @return 统计信息
     */
    Map<String, Object> getOrderStatistics();
    
    /**
     * 根据状态查询订单
     * @param status 订单状态
     * @return 订单列表
     */
    List<RecycleOrder> getOrdersByStatus(OrderStatus status);
}