package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.demo.interceptor.RoleInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private RoleInterceptor roleInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(roleInterceptor)
                .addPathPatterns("/user/**", "/admin/**") // áp dụng cho các URL cần phân quyền
                .excludePathPatterns("/user/login", "/user/register", "/css/**", "/js/**", "/images/**");
        // loại trừ các trang login/register và file static
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // ánh xạ url /uploads/** tới thư mục D:/upload_images/
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:///D:/upload_images/");
    }
}
