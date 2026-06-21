package com.ytbu.campusappbackend;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 匹配所有 /upload/ 下请求
        registry.addResourceHandler("/upload/**")
                // 和FileUploadUtil存储路径一致
                .addResourceLocations("file:D:/upload/");
    }
}