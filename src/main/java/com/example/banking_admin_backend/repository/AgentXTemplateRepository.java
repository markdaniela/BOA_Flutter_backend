package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.AgentXTemplate;

import java.util.List;

@Repository
public interface AgentXTemplateRepository extends MongoRepository<AgentXTemplate,String> {
    List<AgentXTemplate> findByUserIdAndStatus(String userId,String status);
    List<AgentXTemplate> findByStatus(String status);
    List<AgentXTemplate> findByTemplateName(String templateName);
    List<AgentXTemplate> findByCreatedBy(String createdBy);
}
