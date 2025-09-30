package com.smartwaste.alert.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * 用户信息DTO
 */
@Data
public class UserInfoDTO implements Serializable {
    
    /**
     * 用户ID
     */
    private Long id;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 用户状态：0-正常，1-禁用
     */
    private Integer status;
}