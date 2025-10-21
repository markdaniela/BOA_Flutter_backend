package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.RuleTemplate;

import java.util.Optional;
import java.util.List;

@Repository
public interface RuleTemplateRepository extends MongoRepository<RuleTemplate,String> {
    Optional<RuleTemplate> findByTemplateId(String templateId);
    List<RuleTemplate> findByUserIdAndStatus(String userId,String status);
    List<RuleTemplate> findByStatus(String status);
    List<RuleTemplate> findByTriggerType(String triggerType);
    List<RuleTemplate> findByCreatedBy(String createdBy);
}
