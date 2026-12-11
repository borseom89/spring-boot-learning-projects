package com.example.Interceptor.interceptor;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Random;
import java.util.UUID;

@Component
@Order(2)
public class LoggingInterceptor implements HandlerInterceptor{
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String token = request.getHeader("token");

        if (token==null) {
            return false;
        }
        if (token.equals("123")) {
            System.out.println("Incoming Request");
            System.out.println("Method: " + request.getMethod());
            System.out.println("Path: " + request.getRequestURI());
            System.out.println("Client IP: "+ request.getRemoteAddr());

            if (handler instanceof HandlerMethod method) {
                String controllerMethod = method.getBeanType().getName();
                System.out.println("Method: "+controllerMethod);

            }
            return true;
        }

        System.out.println("Wrong INPUT!");
        response.getWriter().write("""
                {
                "message":"Wrong Input"
                }
                """);
        return false;
    }



    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                 @Nullable Exception ex) throws Exception {
        System.out.println("Request Completed");
        String uuid = UUID.randomUUID().toString();
        response.setHeader("UUID",uuid);

        System.out.println("ID: "+uuid);
    }

}
