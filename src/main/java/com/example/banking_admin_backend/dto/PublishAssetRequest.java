package com.example.banking_admin_backend.dto;

public class PublishAssetRequest {

    private String assetId;
    private String assetType; // ICON, WIDGET, THEME, RULE, AGENTX
    private String name;
    private String details;
    private String userId;   // Target customer ID
    private String notes;
    private String category;     // For icons/widgets
    private String subcategory;  // For icons/widgets
    private String triggerType;  // For rules
    private String actionType;   // For rules
    private String widgetScope;  // For rules
    private String colorCode;    // For themes
    private String themeName;    // For themes

    public PublishAssetRequest() {}

    public PublishAssetRequest(String assetId, String assetType, String name,
                               String details, String userId, String notes,
                               String category, String subcategory,
                               String triggerType, String actionType,
                               String widgetScope, String colorCode,
                               String themeName) {
        this.assetId = assetId;
        this.assetType = assetType;
        this.name = name;
        this.details = details;
        this.userId = userId;
        this.notes = notes;
        this.category = category;
        this.subcategory = subcategory;
        this.triggerType = triggerType;
        this.actionType = actionType;
        this.widgetScope = widgetScope;
        this.colorCode = colorCode;
        this.themeName = themeName;
    }

    public String getAssetId() { return assetId; }
    public void setAssetId(String assetId) { this.assetId = assetId; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSubcategory() { return subcategory; }
    public void setSubcategory(String subcategory) { this.subcategory = subcategory; }

    public String getTriggerType() { return triggerType; }
    public void setTriggerType(String triggerType) { this.triggerType = triggerType; }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getWidgetScope() { return widgetScope; }
    public void setWidgetScope(String widgetScope) { this.widgetScope = widgetScope; }

    public String getColorCode() { return colorCode; }
    public void setColorCode(String colorCode) { this.colorCode = colorCode; }

    public String getThemeName() { return themeName; }
    public void setThemeName(String themeName) { this.themeName = themeName; }
}
