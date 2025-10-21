package com.example.banking_admin_backend.dto;

public class ApprovalRequest {

    private String notes;
    private String reason;
    private Boolean complianceOverride;
    private Boolean accessibilityOverride;

    public ApprovalRequest() {}

    public ApprovalRequest(String notes, String reason,
                           Boolean complianceOverride,
                           Boolean accessibilityOverride) {
        this.notes = notes;
        this.reason = reason;
        this.complianceOverride = complianceOverride;
        this.accessibilityOverride = accessibilityOverride;
    }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public Boolean getComplianceOverride() { return complianceOverride; }
    public void setComplianceOverride(Boolean complianceOverride) { this.complianceOverride = complianceOverride; }

    public Boolean getAccessibilityOverride() { return accessibilityOverride; }
    public void setAccessibilityOverride(Boolean accessibilityOverride) { this.accessibilityOverride = accessibilityOverride; }
}
