package com.example.aop.Aspect;

import com.example.aop.dto.ResponceDevice;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Aspect
public class DeviceLoggs {
//
//    @Before("execution(* com.example.aop.DeviceService.add(..))")
//    public void logBefore(JoinPoint joinPoint) throws Exception {
//        System.out.println("Before: "+LocalDateTime.now());
//    }
//
//    @After("execution(* com.example.aop.DeviceService.add(..))")
//    public void logAfter() {
//        System.out.println("After: "+LocalDateTime.now());
//    }
//
//    @AfterReturning(value = "execution(* com.example.aop.DeviceService.add(..))" , returning = "res")
//    public void logAfterReturning(ResponceDevice res) {
////        res.setName("Kurkure!");
////        res.setId(55);
//        System.out.println("DONE UPDATED");
//    }
//`
//    @AfterThrowing(value = "execution(* com.example.aop.DeviceService.add(..))", throwing = "exce")
//    public void logAfterThrowing(Exception exce) {
//        System.out.println("Exception Class: "+exce.getClass().getName());
//        System.out.println("Exception MSG: "+exce.getMessage());
//        System.out.println("Throwing! Logged");
//
//    }

//    @Around("execution(* com.example.aop.DeviceService.add(..))")
//    public ResponceDevice logAfter(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
//        System.out.println("Ar1: "+LocalDateTime.now());
//        try {
//            ResponceDevice responceDevice = (ResponceDevice) proceedingJoinPoint.proceed();
//            System.out.println("Continue!");
//            return responceDevice;
//        } catch (Exception e) {
//            System.out.println("Error");
//            throw e;
//        }
//
//        finally {
//            System.out.println("Ar2: "+LocalDateTime.now());
//        }
//    }

}
