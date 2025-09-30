-- 创建智能垃圾分类设备表
CREATE TABLE IF NOT EXISTS `smart_waste_device` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `station_id` bigint(20) NOT NULL COMMENT '站点ID',
    `device_type` tinyint(1) NOT NULL COMMENT '设备类型：1-称重设备，2-摄像头设备，3-传感器设备，4-显示屏设备，5-控制器设备',
    `device_code` varchar(50) NOT NULL COMMENT '设备编码',
    `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '设备状态：0-离线，1-在线，2-故障',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_station_id` (`station_id`),
    KEY `idx_device_type` (`device_type`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`),
    UNIQUE KEY `uk_device_code` (`device_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能垃圾分类设备表';

-- 插入测试数据
INSERT INTO `smart_waste_device` (`station_id`, `device_type`, `device_code`, `status`) VALUES
(1, 1, 'SCALE_001', 1),
(1, 2, 'CAMERA_001', 1),
(1, 3, 'SENSOR_001', 1),
(2, 1, 'SCALE_002', 1),
(2, 2, 'CAMERA_002', 0),
(3, 1, 'SCALE_003', 1),
(3, 3, 'SENSOR_002', 2),
(4, 4, 'DISPLAY_001', 1),
(5, 5, 'CONTROLLER_001', 1);