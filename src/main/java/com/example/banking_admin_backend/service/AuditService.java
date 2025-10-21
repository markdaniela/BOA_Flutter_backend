package com.example.banking_admin_backend.service;

import com.example.banking_admin_backend.model.AuditLog;
import com.example.banking_admin_backend.repository.AuditLogRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;
    
    @Autowired
    private MongoTemplate mongoTemplate;

    public List<AuditLog> debugFindAllLogs() {
        System.out.println("DEBUG: Using MongoTemplate to pull docs...");
        List<AuditLog> list = mongoTemplate.findAll(AuditLog.class, "audit_logs");
        System.out.println("DEBUG: Found " + list.size() + " docs");
        return list;
    }


    public void logAction(
            String action,
            String entity,
            String entityId,
            String userId,
            Map<String, Object> details,
            String result) {
        AuditLog log = new AuditLog();
        log.setTimestamp(new Date());
        log.setAction(action);
        log.setEntity(entity);
        log.setEntityId(entityId);
        log.setUserId(userId);
        log.setDetails(details);
        log.setResult(result);
        log.setIpAddress("127.0.0.1");
        log.setUserAgent("Spring Boot");
        log.setSessionId("sess" + System.currentTimeMillis());
        log.setDuration(1200);  // sample
        auditLogRepository.save(log);
    }

    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAllByOrderByTimestampDesc();
    }

    public List<AuditLog> getAuditLogsByUser(String userId) {
        return auditLogRepository.findByUserId(userId);
    }

    public List<AuditLog> getAuditLogsByAction(String action) {
        return auditLogRepository.findByAction(action);
    }

    public List<AuditLog> getAuditLogsByEntity(String entity) {
        return auditLogRepository.findByEntity(entity);
    }

    public List<AuditLog> getAuditLogsBySession(String sessionId) {
        return auditLogRepository.findBySessionId(sessionId);
    }

    public List<AuditLog> getRecentAuditLogs() {
        Date now = new Date();
        Date since = new Date(now.getTime() - 24L * 60L * 60L * 1000L);
        return auditLogRepository.findByTimestampBetween(since, now);
    }
}
