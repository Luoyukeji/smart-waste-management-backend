package com.smartwaste.order;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 订单服务启动类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@SpringBootApplication(scanBasePackages = {
    "com.smartwaste.order",
    "com.smartwaste.common"  // 添加 common 包扫描
})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.smartwaste.order.feign")
@MapperScan("com.smartwaste.order.mapper")
public class OrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);
    }
}