package com.example.product_catalog_api.config;

import com.example.product_catalog_api.interceptor.RequestTimingInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final RequestTimingInterceptor requestTimingInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Registers the latency tracking interceptor across all api routes
        registry.addInterceptor(requestTimingInterceptor).addPathPatterns("/**");
    }
}