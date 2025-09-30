package com.smartwaste.order.feign.fallback;

import com.smartwaste.order.dto.UserInfoDTO;
import com.smartwaste.order.feign.UserClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * UserClient Fallback类
 * 当用户服务不可用时提供默认实现
 */
@Slf4j
@Component
public class UserClientFallback implements UserClient {

    @Override
    public UserInfoDTO getUserById(Long userId) {
        log.warn("用户服务不可用，使用Fallback获取用户信息，用户ID：{}", userId);
        
        // 返回模拟的用户信息
        UserInfoDTO userInfo = new UserInfoDTO();
        userInfo.setId(userId);
        userInfo.setUsername("模拟用户" + userId);
        userInfo.setPhone("13800138000");
        userInfo.setEmail("test" + userId + "@example.com");
        userInfo.setStatus(0);
        
        return userInfo;
    }

    @Override
    public Boolean checkUserExists(Long userId) {
        log.warn("用户服务不可用，使用Fallback检查用户是否存在，用户ID：{}", userId);
        
        // 模拟用户存在检查：用户ID大于0则存在
        return userId != null && userId > 0;
    }
}