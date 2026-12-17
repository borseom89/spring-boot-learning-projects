package com.example.aop.Aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class DeviceLoggs {

    @Before("execution(String com.example.aop.DeviceService.add())")
    public void logIN() {
        System.out.println("Device Is Comming!");
    }
}
