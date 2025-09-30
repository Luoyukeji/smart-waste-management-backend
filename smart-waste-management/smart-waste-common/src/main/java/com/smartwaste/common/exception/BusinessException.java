package com.smartwaste.common.exception;

/**
 * 业务异常类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
public class BusinessException extends BaseException {
    
    public BusinessException(String message) {
        super(400, message);
    }
    
    public BusinessException(Integer code, String message) {
        super(code, message);
    }
    
    public BusinessException(Integer code, String message, Throwable cause) {
        super(code, message, cause);
    }
}