package com.example.fundoonotes.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // 🔥 Apply to all service methods
    @Around("execution(* com.example.fundoonotes.service..*(..))")
    public Object logServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();

        log.info("➡ Method Start: {}", methodName);
        log.info("➡ Arguments: {}", args);

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        log.info("⬅ Method End: {}", methodName);
        log.info("⬅ Response: {}", result);
        log.info("⏱ Execution Time: {} ms", (endTime - startTime));

        return result;
    }
    @Before("execution(* com.example..service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Executing: " + joinPoint.getSignature());
    }

    @AfterReturning("execution(* com.example..service.*.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("Completed: " + joinPoint.getSignature());
    }
}