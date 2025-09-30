-- 回收订单表
CREATE TABLE IF NOT EXISTS `recycle_order` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `user_id` bigint(20) NOT NULL COMMENT '用户ID',
    `station_id` bigint(20) NOT NULL COMMENT '回收站ID',
    `weight` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '回收重量（kg）',
    `points` int(11) NOT NULL DEFAULT '0' COMMENT '获得积分',
    `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '订单状态：0-待处理，1-已完成，2-已取消',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_station_id` (`station_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='回收订单表';

-- 初始化数据（可选）
INSERT IGNORE INTO `recycle_order` (`id`, `user_id`, `station_id`, `weight`, `points`, `status`, `create_time`, `update_time`) VALUES
(1, 1001, 2001, 5.50, 55, 1, '2024-01-15 10:30:00', '2024-01-15 10:35:00'),
(2, 1002, 2002, 3.20, 32, 0, '2024-01-15 14:20:00', '2024-01-15 14:20:00'),
(3, 1003, 2001, 8.10, 81, 1, '2024-01-14 09:15:00', '2024-01-14 09:20:00');