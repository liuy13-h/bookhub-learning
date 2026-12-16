package com.bookhub.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.bookhub")   // 扫描 com.bookhub 下所有 @Repository/@Service/@Component
@EnableAspectJAutoProxy         // 开启 Spring AOP 动态代理
public class AppConfig {
}