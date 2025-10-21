package com.example.banking_admin_backend.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "compliance_reports")
public class ComplianceReport {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String submissionId;
    
    @Indexed
    private ObjectId assetId;
    
    @Indexed
    private String assetType;
    
    @Indexed
    private String result; // PASS, FAIL
    
    private List<Map<String, Object>> violations;
    private Map<String, Object> complianceChecks;
    
    @Indexed
    @Field(targetType = FieldType.OBJECT_ID)  // ✅ FIXED: Added annotation
    private String userId;
    
    @Indexed
    private LocalDateTime timestamp;
    
    private String details;
    private String riskLevel;
    private String approvedBy;
    private String reviewNotes;

    public ComplianceReport() {}

    public ComplianceReport(String id, String submissionId, ObjectId assetId,
                           String assetType, String result,
                           List<Map<String, Object>> violations,
                           Map<String, Object> complianceChecks,
                           String userId, LocalDateTime timestamp,
                           String details, String riskLevel,
                           String approvedBy, String reviewNotes) {
        this.id = id;
        this.submissionId = submissionId;
        this.assetId = assetId;
        this.assetType = assetType;
        this.result = result;
        this.violations = violations;
        this.complianceChecks = complianceChecks;
        this.userId = userId;
        this.timestamp = timestamp;
        this.details = details;
        this.riskLevel = riskLevel;
        this.approvedBy = approvedBy;
        this.reviewNotes = reviewNotes;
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

    public Map<String, Object> getComplianceChecks() { return complianceChecks; }
    public void setComplianceChecks(Map<String, Object> complianceChecks) { 
        this.complianceChecks = complianceChecks; 
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public String getReviewNotes() { return reviewNotes; }
    public void setReviewNotes(String reviewNotes) { this.reviewNotes = reviewNotes; }
}
