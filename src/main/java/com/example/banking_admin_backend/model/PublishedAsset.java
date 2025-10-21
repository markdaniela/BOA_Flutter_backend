package com.example.banking_admin_backend.model;

import org.springframework.data.annotation.Id;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "published_assets")
public class PublishedAsset {
    
    @Id
    private String id;
    
    private ObjectId assetId;
    
    @Indexed
    private String assetType; // ICON, WIDGET, THEME, RULE, AGENTX
    
    private String name;
    private String details;
    
    @Indexed
    @Field(targetType = FieldType.OBJECT_ID)  // ✅ FIXED: Added annotation
    private String userId;
    
    @Field(targetType = FieldType.OBJECT_ID)  // ✅ FIXED: Added annotation
    private String publishedBy;
    
    @CreatedDate
    private LocalDateTime publishedAt;
    
    @Indexed
    private String status; // PENDING_APPROVAL, APPROVED, REJECTED
    
    private Map<String, Object> approvalStatus; // compliance, accessibility
    private String notes;
    private String reviewNotes;
    private LocalDateTime reviewedAt;
    
    @Field(targetType = FieldType.OBJECT_ID)  // ✅ FIXED: Added annotation
    private String reviewedBy;

    public PublishedAsset() {}

    public PublishedAsset(String id, ObjectId assetId, String assetType,
                         String name, String details, String userId,
                         String publishedBy, LocalDateTime publishedAt,
                         String status, Map<String, Object> approvalStatus,
                         String notes, String reviewNotes,
                         LocalDateTime reviewedAt, String reviewedBy) {
        this.id = id;
        this.assetId = assetId;
        this.assetType = assetType;
        this.name = name;
        this.details = details;
        this.userId = userId;
        this.publishedBy = publishedBy;
        this.publishedAt = publishedAt;
        this.status = status;
        this.approvalStatus = approvalStatus;
        this.notes = notes;
        this.reviewNotes = reviewNotes;
        this.reviewedAt = reviewedAt;
        this.reviewedBy = reviewedBy;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public ObjectId getAssetId() { return assetId; }
    public void setAssetId(ObjectId assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getPublishedBy() { return publishedBy; }
    public void setPublishedBy(String publishedBy) { this.publishedBy = publishedBy; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Map<String, Object> getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(Map<String, Object> approvalStatus) { 
        this.approvalStatus = approvalStatus; 
    }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getReviewNotes() { return reviewNotes; }
    public void setReviewNotes(String reviewNotes) { this.reviewNotes = reviewNotes; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(String reviewedBy) { this.reviewedBy = reviewedBy; }
}
