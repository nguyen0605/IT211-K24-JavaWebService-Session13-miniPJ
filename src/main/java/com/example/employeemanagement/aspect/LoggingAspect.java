package com.example.employeemanagement.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.employeemanagement.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        logger.info("Đang gọi method controller: {}", joinPoint.getSignature().toShortString());
    }

    @AfterReturning(
            pointcut = "execution(* com.example.employeemanagement.service..*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(Object result) {
        logger.info("Service trả về kết quả: {}", result);
    }

    @Around("execution(* com.example.employeemanagement.controller..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.info("Method {} thực thi trong {} ms", joinPoint.getSignature().toShortString(), executionTime);
        }
    }
}
