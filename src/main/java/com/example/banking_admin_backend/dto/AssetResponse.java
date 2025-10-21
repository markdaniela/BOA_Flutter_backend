package com.example.banking_admin_backend.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class AssetResponse {

    private String id;
    private String assetType;
    private String name;
    private String details;
    private String status;
    private String userId;
    private LocalDateTime publishedAt;
    private Map<String,String> approvalStatus;
    private String notes;

    public AssetResponse() {}

    public AssetResponse(String id, String assetType, String name,
                         String details, String status,
                         String userId, LocalDateTime publishedAt,
                         Map<String,String> approvalStatus,
                         String notes) {
        this.id = id;
        this.assetType = assetType;
        this.name = name;
        this.details = details;
        this.status = status;
        this.userId = userId;
        this.publishedAt = publishedAt;
        this.approvalStatus = approvalStatus;
        this.notes = notes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public Map<String,String> getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(Map<String,String> approvalStatus) { this.approvalStatus = approvalStatus; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
