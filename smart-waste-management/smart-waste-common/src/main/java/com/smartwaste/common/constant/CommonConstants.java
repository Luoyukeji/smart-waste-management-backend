package com.smartwaste.common.constant;

/**
 * 公共常量定义
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
public class CommonConstants {
    
    /**
     * 响应状态码
     */
    public static final Integer SUCCESS_CODE = 200;
    public static final Integer ERROR_CODE = 500;
    public static final Integer BAD_REQUEST_CODE = 400;
    public static final Integer UNAUTHORIZED_CODE = 401;
    public static final Integer FORBIDDEN_CODE = 403;
    public static final Integer NOT_FOUND_CODE = 404;
    
    /**
     * 响应消息
     */
    public static final String SUCCESS_MESSAGE = "操作成功";
    public static final String ERROR_MESSAGE = "系统错误";
    public static final String BAD_REQUEST_MESSAGE = "请求参数错误";
    public static final String UNAUTHORIZED_MESSAGE = "未授权访问";
    public static final String FORBIDDEN_MESSAGE = "禁止访问";
    public static final String NOT_FOUND_MESSAGE = "资源不存在";
    
    /**
     * 日期时间格式
     */
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT = "HH:mm:ss";
    
    /**
     * 字符编码
     */
    public static final String UTF8 = "UTF-8";
    public static final String GBK = "GBK";
    
    /**
     * 逻辑删除标识
     */
    public static final Integer NOT_DELETED = 0;
    public static final Integer DELETED = 1;
    
    /**
     * 默认分页参数
     */
    public static final Integer DEFAULT_PAGE_SIZE = 10;
    public static final Integer DEFAULT_PAGE_NUM = 1;
    
    /**
     * Redis Key 前缀
     */
    public static final String REDIS_KEY_PREFIX = "smart_waste:";
    public static final String REDIS_USER_PREFIX = REDIS_KEY_PREFIX + "user:";
    public static final String REDIS_DEVICE_PREFIX = REDIS_KEY_PREFIX + "device:";
    public static final String REDIS_ORDER_PREFIX = REDIS_KEY_PREFIX + "order:";
    public static final String REDIS_ALERT_PREFIX = REDIS_KEY_PREFIX + "alert:";
    
    /**
     * Token 相关常量
     */
    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final Long TOKEN_EXPIRE_TIME = 7200L; // 2小时
}