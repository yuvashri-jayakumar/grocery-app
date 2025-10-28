package com.demo.config;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    public LoggingAspect() {
        System.out.println("LoggingAspect Called");
    }
    @Pointcut("execution(* com.demo.service.ProductService .*(..))")
    public void productServiceMethods(){

    }

    @Before("productServiceMethods()")
    public void logBefore(JoinPoint joinPoint){
        System.out.println("before execution" + joinPoint.getSignature());
    }

    @AfterReturning("productServiceMethods()")
    public void logAfter(JoinPoint joinPoint){
        System.out.println("after execution" + joinPoint.getSignature());
    }

    @AfterThrowing("productServiceMethods()")
    public void logAfterThrowing(JoinPoint joinPoint){
        System.out.println("after throwing execution" + joinPoint.getSignature());
    }
}
