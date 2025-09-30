package com.smartwaste.alert.config;

import feign.Request;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Feign配置类
 */
@Configuration
public class FeignConfig {

    /**
     * 配置Feign请求超时时间
     */
    @Bean
    public Request.Options feignOptions() {
        // 连接超时5秒，读取超时10秒
        return new Request.Options(5000, TimeUnit.MILLISECONDS, 10000, TimeUnit.MILLISECONDS, true);
    }
}