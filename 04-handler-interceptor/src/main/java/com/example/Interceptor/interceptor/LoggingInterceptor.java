package com.example.Interceptor.interceptor;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Random;

@Component
public class LoggingInterceptor implements HandlerInterceptor{

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        if (handler instanceof HandlerMethod handlerMethod) {
            System.out.println("COntroller: "+handlerMethod.getBeanType().getName());
            System.out.println("methodName; "+handlerMethod.getMethod().getName());
            String s = request.getRequestURI();
            System.out.println(s+" : Pre Handle Called!");
        }

        Random random = new Random();
        int a = random.nextInt(1,3);
        if (a==1) {
            return true;
        }
        System.out.println("Not Completed!");
        return false;
    }


    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                            @Nullable ModelAndView modelAndView) throws Exception {

        System.out.println("POST Handle..");
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                 @Nullable Exception ex) throws Exception {

        System.out.println("After Completion!");
    }

}
