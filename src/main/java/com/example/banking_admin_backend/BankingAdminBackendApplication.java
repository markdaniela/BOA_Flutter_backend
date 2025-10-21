package com.example.banking_admin_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example"})
@EnableMongoRepositories(basePackages = "com.example.banking_admin_backend.repository")
public class BankingAdminBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankingAdminBackendApplication.class, args);
    }
}
