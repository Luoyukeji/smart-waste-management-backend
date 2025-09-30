package com.smartwaste.alert;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 告警服务启动类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = {
    "com.smartwaste.alert",
    "com.smartwaste.common"  // 添加 common 包扫描
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.smartwaste.alert.feign")
@MapperScan("com.smartwaste.alert.mapper")
public class AlertApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlertApplication.class, args);
    }
}