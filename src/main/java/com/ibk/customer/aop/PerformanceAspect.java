package com.ibk.customer.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * 성능 측정 AOP
 * 메서드 실행 시간을 측정하여 느린 거래를 감지
 * IBK 실무에서는 이런 패턴으로 거래 응답시간을 모니터링함
 */
@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SLOW_THRESHOLD_MS = 500;

    /**
     * SVC/BIZ 계층 메서드 실행시간 측정
     */
    @Around("execution(* com.ibk.customer..svc..*(..)) || execution(* com.ibk.customer..biz..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            return result;
        } finally {
            long elapsed = System.currentTimeMillis() - start;
            String methodName = joinPoint.getSignature().toShortString();

            if (elapsed > SLOW_THRESHOLD_MS) {
                log.warn("[AOP-PERF] SLOW! {} — {}ms", methodName, elapsed);
            } else {
                log.debug("[AOP-PERF] {} — {}ms", methodName, elapsed);
            }
        }
    }
}
