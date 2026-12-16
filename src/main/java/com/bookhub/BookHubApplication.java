package com.bookhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // 组合了 @Configuration + @ComponentScan + @EnableAutoConfiguration
public class BookHubApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookHubApplication.class, args);
    }
}