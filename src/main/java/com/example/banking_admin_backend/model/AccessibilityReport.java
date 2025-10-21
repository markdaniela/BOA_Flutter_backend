package com.example.banking_admin_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "accessibility_reports")
public class AccessibilityReport {
    
    @Id
    private String id;  // ✅ FIXED: Changed from ObjectId to String
    
    @Indexed(unique = true)
    private String submissionId;
    
    @Indexed
    private ObjectId assetId;
    
    @Indexed
    private String assetType;
    
    @Indexed
    private String result; // PASS, FAIL
    
    private List<Map<String, Object>> violations;
    private Map<String, Object> accessibilityChecks;
    private String wcagLevel;
    
    @Indexed
    private Integer score;
    
    private String previewUrl;
    
    @Indexed
    @Field(targetType = FieldType.OBJECT_ID)  // ✅ FIXED: Added annotation
    private String userId;
    
    @Indexed
    private LocalDateTime timestamp;
    
    private Map<String, Object> details;
    private List<String> toolsUsed;
    private String testEnvironment;

    public AccessibilityReport() {}

    public AccessibilityReport(String id, String submissionId, ObjectId assetId,
                              String assetType, String result,
                              List<Map<String, Object>> violations,
                              Map<String, Object> accessibilityChecks,
                              String wcagLevel, Integer score, String previewUrl,
                              String userId, LocalDateTime timestamp,
                              Map<String, Object> details, List<String> toolsUsed,
                              String testEnvironment) {
        this.id = id;
        this.submissionId = submissionId;
        this.assetId = assetId;
        this.assetType = assetType;
        this.result = result;
        this.violations = violations;
        this.accessibilityChecks = accessibilityChecks;
        this.wcagLevel = wcagLevel;
        this.score = score;
        this.previewUrl = previewUrl;
        this.userId = userId;
        this.timestamp = timestamp;
        this.details = details;
        this.toolsUsed = toolsUsed;
        this.testEnvironment = testEnvironment;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSubmissionId() { return submissionId; }
    public void setSubmissionId(String submissionId) { this.submissionId = submissionId; }

    public ObjectId getAssetId() { return assetId; }
    public void setAssetId(ObjectId assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public List<Map<String, Object>> getViolations() { return violations; }
    public void setViolations(List<Map<String, Object>> violations) { this.violations = violations; }

    public Map<String, Object> getAccessibilityChecks() { return accessibilityChecks; }
    public void setAccessibilityChecks(Map<String, Object> accessibilityChecks) { 
        this.accessibilityChecks = accessibilityChecks; 
    }

    public String getWcagLevel() { return wcagLevel; }
    public void setWcagLevel(String wcagLevel) { this.wcagLevel = wcagLevel; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public String getPreviewUrl() { return previewUrl; }
    public void setPreviewUrl(String previewUrl) { this.previewUrl = previewUrl; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Map<String, Object> getDetails() { return details; }
    public void setDetails(Map<String, Object> details) { this.details = details; }

    public List<String> getToolsUsed() { return toolsUsed; }
    public void setToolsUsed(List<String> toolsUsed) { this.toolsUsed = toolsUsed; }

    public String getTestEnvironment() { return testEnvironment; }
    public void setTestEnvironment(String testEnvironment) { this.testEnvironment = testEnvironment; }
}
