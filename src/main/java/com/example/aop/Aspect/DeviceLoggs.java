package com.example.aop.Aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Aspect
public class DeviceLoggs {

    @Before("execution(boolean com.example.aop.DeviceService.add(com.example.aop.Device))")
    public void logBefore(JoinPoint joinPoint) throws Exception {
        System.out.println("Before: "+LocalDateTime.now());
    }

    @After("execution(boolean com.example.aop.DeviceService.add(com.example.aop.Device))")
    public void logAfter() {
        System.out.println("After: "+LocalDateTime.now());
    }

    @AfterReturning(value = "execution(boolean com.example.aop.DeviceService.add(com.example.aop.Device))" , returning = "res")
    public void logAfterReturning(boolean res) {
        if (res) {
            System.out.println("Returning! Logged");
        }
    }

//    @AfterThrowing("execution(boolean com.example.aop.DeviceService.add(com.example.aop.Device))")
//    public void logAfterThrowing() {
//        System.out.println("Throwing! Logged");
//    }

}
