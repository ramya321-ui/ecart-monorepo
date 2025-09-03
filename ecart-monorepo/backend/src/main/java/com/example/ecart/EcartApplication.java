package com.example.ecart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.ecart", "com.example.controller"})
public class EcartApplication {
    public static void main(String[] args) {
        SpringApplication.run(EcartApplication.class, args);
    }
}
