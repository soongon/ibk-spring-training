package com.ibk.customer.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * 로깅 AOP
 * IBK POST 시스템의 Interceptor와 유사한 역할:
 *   - SVC 계층 메서드 호출 시 자동으로 입력 파라미터 로깅
 *   - 예외 발생 시 에러 로그 자동 기록
 */
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    /**
     * SVC 계층 메서드 호출 전 파라미터 로깅
     */
    @Before("execution(* com.ibk.customer..svc..*(..))")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());
        log.info("[AOP-LOG] 호출: {} | 파라미터: {}", methodName, args);
    }

    /**
     * 예외 발생 시 에러 로깅
     */
    @AfterThrowing(pointcut = "execution(* com.ibk.customer..*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().toShortString();
        log.error("[AOP-ERROR] {} 에서 예외 발생: {}", methodName, ex.getMessage());
    }
}
