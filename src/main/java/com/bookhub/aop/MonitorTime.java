package com.bookhub.aop;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)          // 贴在方法上
@Retention(RetentionPolicy.RUNTIME)  // 运行期保留，让 Spring AOP 能读到
public @interface MonitorTime {
}