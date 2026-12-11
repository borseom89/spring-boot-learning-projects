package com.example.Interceptor.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.webmvc.autoconfigure.WebMvcRegistrations;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Component
@Order(1)
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String auth = request.getHeader("auth");

        if (auth.equals("1234")) {
            System.out.println("Welcome to Auth!");
            return true;
        }

        System.out.println("Client tried to login with this IP: "+request.getRemoteAddr());
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        ;
        return false;
    }
}
