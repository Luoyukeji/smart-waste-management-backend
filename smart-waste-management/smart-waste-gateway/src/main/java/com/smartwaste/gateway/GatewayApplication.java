package com.smartwaste.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 网关服务启动类
 * 
 * @author SmartWaste
 */
@SpringBootApplication(scanBasePackages = {
    "com.smartwaste.gateway",
    "com.smartwaste.common"  // 添加 common 包扫描
})
public class GatewayApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}