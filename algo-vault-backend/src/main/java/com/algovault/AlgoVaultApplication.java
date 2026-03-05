package com.algovault;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.algovault")
public class AlgoVaultApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlgoVaultApplication.class, args);
    }
}
