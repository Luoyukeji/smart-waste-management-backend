package com.smartwaste.common.exception;

/**
 * 基础异常类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
public class BaseException extends RuntimeException {
    
    private Integer code;
    
    public BaseException(String message) {
        super(message);
        this.code = 500;
    }
    
    public BaseException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    
    public BaseException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public void setCode(Integer code) {
        this.code = code;
    }
}