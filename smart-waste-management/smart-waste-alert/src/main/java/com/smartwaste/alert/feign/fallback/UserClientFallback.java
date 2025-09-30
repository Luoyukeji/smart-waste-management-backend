package com.smartwaste.alert.feign.fallback;

import com.smartwaste.alert.dto.UserInfoDTO;
import com.smartwaste.alert.feign.UserClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 用户服务降级处理
 */
@Slf4j
@Component
public class UserClientFallback implements UserClient {
    
    @Override
    public UserInfoDTO getUserInfo(Long userId) {
        log.error("调用用户服务失败，userId: {}", userId);
        UserInfoDTO dto = new UserInfoDTO();
        dto.setId(userId);
        dto.setUsername("未知用户");
        return dto;
    }
}