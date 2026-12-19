package com.example.aop.Aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DeviceTime {

    @Before("execution(* com.example.aop.DeviceService.* (*))")
    public void logBefore() {
        System.out.println("Logging Right Now!");
    }
}
