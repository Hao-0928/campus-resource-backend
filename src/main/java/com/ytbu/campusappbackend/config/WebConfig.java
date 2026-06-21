package com.ytbu.campusappbackend.config;

import com.ytbu.campusappbackend.interceptor.LoginInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Resource
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/user/login",
                        "/user/register",
                        "/resource/list",
                        "/share/public/list",
                        // 放行图片静态资源，不走登录校验
                        "/upload/**"
                );
    }

    // 新增静态资源映射，解决找不到文件500报错
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 访问路径 /upload/xxx → 映射到本地D:/upload/
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:D:/upload/");
    }
}