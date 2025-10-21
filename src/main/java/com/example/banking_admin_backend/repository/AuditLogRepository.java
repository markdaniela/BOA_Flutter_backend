package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.AuditLog;

import java.util.Date;
import java.util.List;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
    List<AuditLog> findAllByOrderByTimestampDesc();
    List<AuditLog> findByUserId(String userId);
    List<AuditLog> findByAction(String action);
    List<AuditLog> findByEntity(String entity);
    List<AuditLog> findBySessionId(String sessionId);
    List<AuditLog> findByTimestampBetween(Date start, Date end);
}
