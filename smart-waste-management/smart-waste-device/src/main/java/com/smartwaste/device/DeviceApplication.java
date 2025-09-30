package com.smartwaste.device;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 设备服务启动类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = {
    "com.smartwaste.device",
    "com.smartwaste.common"  // 添加 common 包扫描
})
@EnableDiscoveryClient
@MapperScan("com.smartwaste.device.mapper")
public class DeviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeviceApplication.class, args);
    }
}