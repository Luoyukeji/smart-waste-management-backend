package com.smartwaste.alert.feign;

import com.smartwaste.alert.dto.UserInfoDTO;
import com.smartwaste.alert.feign.fallback.UserClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务Feign客户端
 */
@FeignClient(
    name = "smart-waste-user",
    path = "/user",
    fallback = UserClientFallback.class
)
public interface UserClient {
    
    /**
     * 根据用户ID获取用户信息
     */
    @GetMapping("/info/{userId}")
    UserInfoDTO getUserInfo(@PathVariable("userId") Long userId);
}