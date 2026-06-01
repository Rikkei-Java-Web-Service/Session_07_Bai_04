package com.rikkei.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceLoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.rikkei.bai4.service.*.*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Exception ex) {
        System.err.println("[AUDIT LOG] Exception tại: " + joinPoint.getSignature().toShortString());
        System.err.println("[AUDIT LOG] Loại lỗi: " + ex.getClass().getName());
        System.err.println("[AUDIT LOG] Chi tiết: " + ex.getMessage());
        System.err.println("[AUDIT LOG] StackTrace (nội bộ): " + ex.getStackTrace()[0]);
    }
}
