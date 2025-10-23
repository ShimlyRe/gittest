package com.study.mybatis.Aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class StuAdvice {
    @Pointcut("execution(* com.study.mybatis.service.*Service.*(..))")
    private void pt(){}

    @Around("StuAdvice.pt()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object proceed = pjp.proceed();
        Long endTime = System.currentTimeMillis();
        System.out.println("<耗时>" + (endTime - startTime) + "ms");
        return proceed;
    }
}
