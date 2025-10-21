package com.example.banking_admin_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.mongo.MongoClientSettingsBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

import com.mongodb.ConnectionString;

@Configuration
@EnableMongoAuditing
public class MongoClientConfig {

    @Value("${spring.data.mongodb.uri}")
    private String mongoUri;

    @Bean
    public MongoClientSettingsBuilderCustomizer customizer() {
        return builder -> builder.applyConnectionString(new ConnectionString(mongoUri));
    }
}
