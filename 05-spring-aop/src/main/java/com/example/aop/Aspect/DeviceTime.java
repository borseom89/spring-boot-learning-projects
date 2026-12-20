package com.example.aop.Aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DeviceTime {

    @Pointcut("@annotation(jdk.jfr.Timestamp) || bean(deviceService)")
    public void logMethodMethod() {}

    @Before("logMethodMethod()")
    public void logBefore() {
        System.out.println("Logging Right Now!");
    }
}
