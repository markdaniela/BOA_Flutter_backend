package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.model.AuditLog;
import com.example.banking_admin_backend.service.AuditService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import org.springframework.context.ApplicationContext;


import java.util.List;

@RestController
@RequestMapping("/audit")
public class AuditController {

	@Autowired
	private ApplicationContext applicationContext;
	
	@PostConstruct
	public void logMappings() {
		System.out.println(">>> Inside logMappings() method <<<"); 
	    RequestMappingHandlerMapping mapping = applicationContext.getBean(RequestMappingHandlerMapping.class);
	    mapping.getHandlerMethods().forEach((key, value) -> {
	        System.out.println("Mapped: " + key + " -> " + value);
	    });
	}
    @Autowired
    private AuditService auditService;

    @GetMapping("/logs")
    public ResponseEntity<List<AuditLog>> getAllLogs() {
        return ResponseEntity.ok(auditService.getAllAuditLogs());
    }

    @GetMapping("/logs/user/{userId}")
    public ResponseEntity<List<AuditLog>> getLogsByUser(@PathVariable String userId) {
        return ResponseEntity.ok(auditService.getAuditLogsByUser(userId));
    }
    
    @GetMapping("/logs/debug")
    public ResponseEntity<List<AuditLog>> debugLogs() {
        return ResponseEntity.ok(auditService.debugFindAllLogs());
    }


    @GetMapping("/logs/action/{action}")
    public ResponseEntity<List<AuditLog>> getLogsByAction(@PathVariable String action) {
        return ResponseEntity.ok(auditService.getAuditLogsByAction(action));
    }

    @GetMapping("/logs/entity/{entity}")
    public ResponseEntity<List<AuditLog>> getLogsByEntity(@PathVariable String entity) {
        return ResponseEntity.ok(auditService.getAuditLogsByEntity(entity));
    }

    @GetMapping("/logs/session/{sessionId}")
    public ResponseEntity<List<AuditLog>> getLogsBySession(@PathVariable String sessionId) {
        return ResponseEntity.ok(auditService.getAuditLogsBySession(sessionId));
    }

    @GetMapping("/logs/recent")
    public ResponseEntity<List<AuditLog>> getRecentLogs() {
        return ResponseEntity.ok(auditService.getRecentAuditLogs());
    }
}

