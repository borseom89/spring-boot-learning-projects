package com.example.aop.Aspect;

import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class DeviceLoggs {

    public void logIN() {
        System.out.println("Device Is Cumming!");
    }
}
