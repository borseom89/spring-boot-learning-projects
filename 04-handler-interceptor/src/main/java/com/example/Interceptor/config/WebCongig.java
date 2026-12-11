package com.example.Interceptor.config;

import com.example.Interceptor.interceptor.AuthInterceptor;
import com.example.Interceptor.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebCongig implements WebMvcConfigurer {

    private AuthInterceptor authInterceptor;
    private LoggingInterceptor loggingInterceptor;

    public WebCongig(LoggingInterceptor loggingInterceptor, AuthInterceptor authInterceptor) {
        this.loggingInterceptor = loggingInterceptor;
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/admin/**")
                .order(1);
        registry.addInterceptor(loggingInterceptor)
                .order(2);
    }
}
