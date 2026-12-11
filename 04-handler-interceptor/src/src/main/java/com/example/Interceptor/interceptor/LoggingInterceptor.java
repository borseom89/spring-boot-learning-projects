package com.example.Interceptor.interceptor;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Random;

import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.method;

@Component
public class LoggingInterceptor implements HandlerInterceptor{

    private String msg;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        System.out.println("Come to PreHandle");

        if (handler instanceof HandlerMethod method) {

            msg = method.getBeanType().toString();

            System.out.println(msg);

            response.setHeader("XID",msg);

            Random random = new Random();
            int a = random.nextInt(1,3);

            if (a==2) {
                System.out.println("Failed Bro!");
                return false;
            }
            System.out.println("Amazing its Passed");
        }
        return true;
    }


    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                            @Nullable ModelAndView modelAndView) throws Exception {
        response.setHeader("XIP: ",msg);
        System.out.println("POST Handle..");
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                 @Nullable Exception ex) throws Exception {


        System.out.println("After Completion!");
    }

}
