package com.example.banking_admin_backend.dto;

public class AccessibilityCheckRequest {
    
    private String submissionId;
    private String assetId;  // ✅ FIXED: Changed from ObjectId to String
    private String assetType;
    private String userId;

    public AccessibilityCheckRequest() {}

    public AccessibilityCheckRequest(String submissionId, String assetId,
                                    String assetType, String userId) {
        this.submissionId = submissionId;
        this.assetId = assetId;
        this.assetType = assetType;
        this.userId = userId;
    }

    // Getters and Setters
    public String getSubmissionId() { return submissionId; }
    public void setSubmissionId(String submissionId) { this.submissionId = submissionId; }

    public String getAssetId() { return assetId; }
    public void setAssetId(String assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
