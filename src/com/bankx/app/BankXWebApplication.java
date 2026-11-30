package com.bankx.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.bankx")
public class BankXWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankXWebApplication.class, args);
    }
}
