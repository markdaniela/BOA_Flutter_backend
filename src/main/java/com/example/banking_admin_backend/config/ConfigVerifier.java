package com.example.banking_admin_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ConfigVerifier {

    @Value("${spring.data.mongodb.uri:NOT SET}")
    private String mongoUri;

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        System.out.println("Effective MongoDB URI: " + mongoUri);
    }
}
