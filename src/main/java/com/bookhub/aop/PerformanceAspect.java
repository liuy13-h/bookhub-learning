package com.bookhub.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect     // 声明这是一个切面（对应 CH04 P53）
@Component  // 切面本身也要交给 Spring 容器管理
public class PerformanceAspect {

    // @Around 环绕通知 + @annotation 切点表达式：拦截所有贴了 @MonitorTime 的方法
    @Around("@annotation(com.bookhub.aop.MonitorTime)")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.nanoTime();
        try {
            return pjp.proceed(); // 放行：真正执行目标方法
        } finally {
            long costUs = (System.nanoTime() - start) / 1000;
            System.out.println("[AOP监控] " + pjp.getSignature().toShortString()
                    + " 耗时: " + costUs + " 微秒");
        }
    }
}