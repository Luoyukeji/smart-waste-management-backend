-- 创建智能垃圾分类站点表
CREATE TABLE IF NOT EXISTS `smart_waste_station` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` varchar(100) NOT NULL COMMENT '站点名称',
    `address` varchar(200) NOT NULL COMMENT '站点地址',
    `longitude` decimal(10,6) NOT NULL COMMENT '经度',
    `latitude` decimal(10,6) NOT NULL COMMENT '纬度',
    `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '站点状态：0-禁用，1-启用',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能垃圾分类站点表';

-- 插入测试数据
INSERT INTO `smart_waste_station` (`name`, `address`, `longitude`, `latitude`, `status`) VALUES
('中心站点', '北京市朝阳区建国路88号', 116.483042, 39.908042, 1),
('东区站点', '北京市朝阳区东三环中路', 116.461939, 39.921470, 1),
('西区站点', '北京市海淀区中关村大街', 116.316833, 39.983424, 1),
('南区站点', '北京市丰台区南三环西路', 116.352792, 39.854202, 0),
('北区站点', '北京市昌平区回龙观', 116.336378, 40.072535, 1);