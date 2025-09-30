package com.smartwaste.order.feign;

import com.smartwaste.order.dto.UserInfoDTO;
import com.smartwaste.order.feign.fallback.UserClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务Feign客户端
 */
@FeignClient(name = "smart-waste-user", path = "/user/users", fallback = UserClientFallback.class)
public interface UserClient {
    
    /**
     * 根据用户ID查询用户信息
     * @param userId 用户ID
     * @return 用户信息
     */
    @GetMapping("/{userId}")
    UserInfoDTO getUserById(@PathVariable("userId") Long userId);
    
    /**
     * 检查用户是否存在
     * @param userId 用户ID
     * @return 用户是否存在
     */
    @GetMapping("/check/{userId}")
    Boolean checkUserExists(@PathVariable("userId") Long userId);
}