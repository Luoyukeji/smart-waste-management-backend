package com.smartwaste.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.order.entity.RecycleOrder;
import com.smartwaste.order.enums.OrderStatus;
import com.smartwaste.order.feign.UserClient;
import com.smartwaste.order.mapper.OrderMapper;
import com.smartwaste.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单服务实现类
 */
@Slf4j
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, RecycleOrder> implements OrderService {

    @Autowired
    private UserClient userClient;

    @Override
    public RecycleOrder createOrder(RecycleOrder order) {
        // 验证用户是否存在
        if (order.getUserId() == null) {
            throw new RuntimeException("用户ID不能为空");
        }
        
        try {
            Boolean userExists = userClient.checkUserExists(order.getUserId());
            if (userExists == null || !userExists) {
                throw new RuntimeException("用户不存在，用户ID：" + order.getUserId());
            }
            log.info("用户验证通过，用户ID：{}", order.getUserId());
        } catch (Exception e) {
            log.error("调用用户服务失败，用户ID：{}，错误：{}", order.getUserId(), e.getMessage());
            throw new RuntimeException("用户服务调用失败，请稍后重试");
        }
        // 设置订单状态为待处理
        order.setStatus(OrderStatus.PENDING);
        
        // 计算积分：重量 * 10
        if (order.getWeight() != null) {
            int points = (int) (order.getWeight() * 10);
            order.setPoints(points);
        }
        
        // 保存订单
        boolean success = save(order);
        if (success) {
            log.info("创建订单成功，订单ID：{}，用户ID：{}，重量：{}kg，积分：{}", 
                    order.getId(), order.getUserId(), order.getWeight(), order.getPoints());
            return order;
        } else {
            log.error("创建订单失败，用户ID：{}，回收站ID：{}", order.getUserId(), order.getStationId());
            throw new RuntimeException("创建订单失败");
        }
    }

    @Override
    public Page<RecycleOrder> getOrderList(Long userId, Integer page, Integer size) {
        // 设置分页参数
        Page<RecycleOrder> pageInfo = new Page<>(page == null ? 1 : page, size == null ? 10 : size);
        
        // 构建查询条件
        LambdaQueryWrapper<RecycleOrder> queryWrapper = new LambdaQueryWrapper<>();
        
        // 如果指定了用户ID，则按用户ID查询
        if (userId != null) {
            queryWrapper.eq(RecycleOrder::getUserId, userId);
        }
        
        // 按创建时间倒序排列
        queryWrapper.orderByDesc(RecycleOrder::getCreateTime);
        
        // 执行分页查询
        return page(pageInfo, queryWrapper);
    }

    @Override
    public List<RecycleOrder> getAllOrders() {
        // 查询所有订单，按创建时间倒序排列
        LambdaQueryWrapper<RecycleOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(RecycleOrder::getCreateTime);
        return list(queryWrapper);
    }

    @Override
    public RecycleOrder getOrderById(Long orderId) {
        if (orderId == null) {
            throw new RuntimeException("订单ID不能为空");
        }
        
        RecycleOrder order = getById(orderId);
        if (order == null) {
            log.warn("订单不存在，订单ID：{}", orderId);
            throw new RuntimeException("订单不存在，订单ID：" + orderId);
        }
        
        log.info("查询订单详情成功，订单ID：{}", orderId);
        return order;
    }

    @Override
    public boolean updateOrderStatus(Long orderId, OrderStatus status) {
        if (orderId == null || status == null) {
            throw new RuntimeException("订单ID和状态不能为空");
        }
        
        // 检查订单是否存在
        RecycleOrder order = getById(orderId);
        if (order == null) {
            log.warn("订单不存在，无法更新状态，订单ID：{}", orderId);
            throw new RuntimeException("订单不存在，订单ID：" + orderId);
        }
        
        // 更新订单状态
        order.setStatus(status);
        boolean success = updateById(order);
        
        if (success) {
            log.info("更新订单状态成功，订单ID：{}，新状态：{}", orderId, status.getDesc());
        } else {
            log.error("更新订单状态失败，订单ID：{}，新状态：{}", orderId, status.getDesc());
        }
        
        return success;
    }

    @Override
    public Map<String, Object> getOrderStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        
        // 获取总订单数
        long totalOrders = count();
        statistics.put("totalOrders", totalOrders);
        
        // 获取各状态订单数量
        LambdaQueryWrapper<RecycleOrder> queryWrapper = new LambdaQueryWrapper<>();
        
        queryWrapper.eq(RecycleOrder::getStatus, OrderStatus.PENDING);
        long pendingOrders = count(queryWrapper);
        statistics.put("pendingOrders", pendingOrders);
        
        queryWrapper.clear();
        queryWrapper.eq(RecycleOrder::getStatus, OrderStatus.COMPLETED);
        long completedOrders = count(queryWrapper);
        statistics.put("completedOrders", completedOrders);
        
        queryWrapper.clear();
        queryWrapper.eq(RecycleOrder::getStatus, OrderStatus.CANCELLED);
        long cancelledOrders = count(queryWrapper);
        statistics.put("cancelledOrders", cancelledOrders);
        
        // 获取总回收重量和总积分
        List<RecycleOrder> allOrders = list();
        double totalWeight = allOrders.stream()
                .filter(order -> order.getWeight() != null)
                .mapToDouble(RecycleOrder::getWeight)
                .sum();
        int totalPoints = allOrders.stream()
                .filter(order -> order.getPoints() != null)
                .mapToInt(RecycleOrder::getPoints)
                .sum();
        
        statistics.put("totalWeight", totalWeight);
        statistics.put("totalPoints", totalPoints);
        
        log.info("获取订单统计信息成功，总订单数：{}，待处理：{}，已完成：{}，已取消：{}", 
                totalOrders, pendingOrders, completedOrders, cancelledOrders);
        
        return statistics;
    }

    @Override
    public List<RecycleOrder> getOrdersByStatus(OrderStatus status) {
        if (status == null) {
            throw new RuntimeException("订单状态不能为空");
        }
        
        LambdaQueryWrapper<RecycleOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(RecycleOrder::getStatus, status);
        queryWrapper.orderByDesc(RecycleOrder::getCreateTime);
        
        List<RecycleOrder> orders = list(queryWrapper);
        log.info("根据状态查询订单成功，状态：{}，数量：{}", status.getDesc(), orders.size());
        
        return orders;
    }
}