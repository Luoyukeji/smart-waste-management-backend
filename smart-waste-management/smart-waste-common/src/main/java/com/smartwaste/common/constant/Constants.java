package com.smartwaste.common.constant;

/**
 * 系统常量类
 */
public class Constants {
    
    /**
     * 通用状态常量
     */
    public static final class Status {
        /**
         * 正常状态
         */
        public static final Integer NORMAL = 0;
        
        /**
         * 禁用状态
         */
        public static final Integer DISABLED = 1;
        
        /**
         * 删除状态
         */
        public static final Integer DELETED = 2;
    }
    
    /**
     * 用户相关常量
     */
    public static final class User {
        /**
         * 普通用户角色
         */
        public static final String ROLE_USER = "user";
        
        /**
         * 清运人员角色
         */
        public static final String ROLE_CLEANER = "cleaner";
        
        /**
         * 管理员角色
         */
        public static final String ROLE_ADMIN = "admin";
        
        /**
         * 默认密码
         */
        public static final String DEFAULT_PASSWORD = "123456";
    }
    
    /**
     * 设备相关常量
     */
    public static final class Device {
        /**
         * 设备在线状态
         */
        public static final Integer ONLINE = 1;
        
        /**
         * 设备离线状态
         */
        public static final Integer OFFLINE = 0;
        
        /**
         * 设备故障状态
         */
        public static final Integer FAULT = 2;
        
        /**
         * 设备类型 - 称重设备
         */
        public static final String TYPE_WEIGH = "weigh";
        
        /**
         * 设备类型 - 烟感设备
         */
        public static final String TYPE_SMOKE = "smoke";
        
        /**
         * 设备类型 - 摄像头
         */
        public static final String TYPE_CAMERA = "camera";
        
        /**
         * 设备类型 - 灯光
         */
        public static final String TYPE_LIGHT = "light";
        
        /**
         * 设备类型 - 门禁
         */
        public static final String TYPE_DOOR = "door";
        
        /**
         * 设备类型 - 满溢传感器
         */
        public static final String TYPE_OVERFLOW = "overflow";
        
        /**
         * 设备类型 - 音响
         */
        public static final String TYPE_SPEAKER = "speaker";
    }
    
    /**
     * 订单相关常量
     */
    public static final class Order {
        /**
         * 订单状态 - 待处理
         */
        public static final Integer STATUS_PENDING = 0;
        
        /**
         * 订单状态 - 处理中
         */
        public static final Integer STATUS_PROCESSING = 1;
        
        /**
         * 订单状态 - 已完成
         */
        public static final Integer STATUS_COMPLETED = 2;
        
        /**
         * 订单状态 - 已取消
         */
        public static final Integer STATUS_CANCELLED = 3;
        
        /**
         * 订单类型 - 直接上门回收
         */
        public static final String TYPE_DIRECT = "direct";
        
        /**
         * 订单类型 - 智能回收机自助投递
         */
        public static final String TYPE_SELF_SERVICE = "self_service";
        
        /**
         * 订单类型 - 预约上门回收
         */
        public static final String TYPE_APPOINTMENT = "appointment";
    }
    
    /**
     * 告警相关常量
     */
    public static final class Alert {
        /**
         * 告警级别 - 低
         */
        public static final Integer LEVEL_LOW = 1;
        
        /**
         * 告警级别 - 中
         */
        public static final Integer LEVEL_MEDIUM = 2;
        
        /**
         * 告警级别 - 高
         */
        public static final Integer LEVEL_HIGH = 3;
        
        /**
         * 告警类型 - 满溢告警
         */
        public static final String TYPE_OVERFLOW = "overflow";
        
        /**
         * 告警类型 - 烟感告警
         */
        public static final String TYPE_SMOKE = "smoke";
        
        /**
         * 告警类型 - 设备故障告警
         */
        public static final String TYPE_DEVICE_FAULT = "device_fault";
        
        /**
         * 告警状态 - 未处理
         */
        public static final Integer STATUS_UNHANDLED = 0;
        
        /**
         * 告警状态 - 处理中
         */
        public static final Integer STATUS_HANDLING = 1;
        
        /**
         * 告警状态 - 已处理
         */
        public static final Integer STATUS_HANDLED = 2;
    }
    
    /**
     * 系统配置常量
     */
    public static final class Config {
        /**
         * 自动关门时间（秒）
         */
        public static final Integer DEFAULT_DOOR_CLOSE_TIME = 240;
        
        /**
         * 到账周期（小时）
         */
        public static final Integer DEFAULT_SETTLEMENT_CYCLE = 24;
        
        /**
         * 重量到积分比例
         */
        public static final Double DEFAULT_WEIGHT_TO_POINTS_RATIO = 1.0;
        
        /**
         * 积分到金额比例
         */
        public static final Double DEFAULT_POINTS_TO_MONEY_RATIO = 0.01;
    }
    
    /**
     * HTTP状态码常量
     */
    public static final class HttpStatus {
        /**
         * 操作成功
         */
        public static final Integer SUCCESS = 200;
        
        /**
         * 未授权
         */
        public static final Integer UNAUTHORIZED = 401;
        
        /**
         * 禁止访问
         */
        public static final Integer FORBIDDEN = 403;
        
        /**
         * 资源不存在
         */
        public static final Integer NOT_FOUND = 404;
        
        /**
         * 服务器内部错误
         */
        public static final Integer INTERNAL_ERROR = 500;
    }
    
    /**
     * 时间相关常量
     */
    public static final class Time {
        /**
         * 一天毫秒数
         */
        public static final Long ONE_DAY_MILLIS = 24 * 60 * 60 * 1000L;
        
        /**
         * 一小时毫秒数
         */
        public static final Long ONE_HOUR_MILLIS = 60 * 60 * 1000L;
        
        /**
         * 一分钟毫秒数
         */
        public static final Long ONE_MINUTE_MILLIS = 60 * 1000L;
    }
}