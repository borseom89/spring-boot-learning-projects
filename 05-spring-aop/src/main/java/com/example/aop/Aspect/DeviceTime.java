package com.example.aop.Aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DeviceTime {

    @Pointcut("execution(String com.example.aop..*Student(..))")
    public void logMethodMethod() {}

    @Pointcut("target(com.example.aop.DeviceService)")
    public void logMethodWithin() {}

    @Before("logMethodWithin()")
    public void logBefore() {
        System.out.println("Logging Right Now!");
    }
}
