package com.example.aspectproject.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.aspectproject.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Метод башталды (logBefore): " + joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.example.aspectproject.service.*.*(..))", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {
        System.out.println("Метод бутуу:(logAfter) " + joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut = "execution(* com.example.aspectproject.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint joinPoint, Throwable ex) {
        System.out.println("Метод катасы (logError)" + joinPoint.getSignature().getName() + ": " + ex.getMessage());
    }

    @Around("execution(* com.example.aspectproject.service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long time = System.currentTimeMillis() - start;
        System.out.println("(logExecutionTime)"+"⏱️ " + joinPoint.getSignature().getName() + " коротулган убакыт " + time + " миллисекунд");
        return result;
    }
}