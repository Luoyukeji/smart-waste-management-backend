package com.smartwaste.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 用户服务启动类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = {
    "com.smartwaste.user",
    "com.smartwaste.common"  // 添加 common 包扫描
})
@EnableDiscoveryClient
@MapperScan("com.smartwaste.user.mapper")
public class UserApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
    }
}