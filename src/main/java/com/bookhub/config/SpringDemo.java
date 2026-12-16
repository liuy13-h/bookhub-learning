package com.bookhub;

import com.bookhub.config.AppConfig;
import com.bookhub.service.BookService;
import com.bookhub.service.LoginService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringDemo {
    public static void main(String[] args) {
        try (var ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
            // 1. 验证 IoC 单例作用域（CH04 P46）：默认 singleton，两次拿的是同一个对象
            BookService s1 = ctx.getBean(BookService.class);
            BookService s2 = ctx.getBean(BookService.class);
            System.out.println("两次获取是否同一实例: " + (s1 == s2));

            // 2. 验证 AOP 代理对象类名（CH04 P61）：BookService 没实现接口，Spring 用 CGLIB 生成子类代理
            System.out.println("实际拿到的类名: " + s1.getClass().getName());

            // 3. 调用业务方法，观察切面自动打印耗时
            System.out.println("图书数量: " + s1.listAllBooks().size());
            LoginService loginService = ctx.getBean(LoginService.class);
            System.out.println("登录结果: " + loginService.login("reader", "123456").isSuccess());
        }
    }
}