package com.example.banking_admin_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "agentx_templates")
public class AgentXTemplate {
    @Id
    private String id;

    private String templateName;
    private Boolean allowTheme;
    private Boolean allowIcons;
    private Boolean allowWallpaper;
    private Boolean allowWidgets;
    private List<String> requiredWidgets;
    private Integer maxDuration;
    private Map<String,Object> configuration;

    @Indexed
    private String userId;

    @Indexed
    private String status;

    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AgentXTemplate() {}

    public AgentXTemplate(String id, String templateName, Boolean allowTheme,
                          Boolean allowIcons, Boolean allowWallpaper, Boolean allowWidgets,
                          List<String> requiredWidgets, Integer maxDuration,
                          Map<String,Object> configuration, String userId, String status,
                          String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.templateName = templateName;
        this.allowTheme = allowTheme;
        this.allowIcons = allowIcons;
        this.allowWallpaper = allowWallpaper;
        this.allowWidgets = allowWidgets;
        this.requiredWidgets = requiredWidgets;
        this.maxDuration = maxDuration;
        this.configuration = configuration;
        this.userId = userId;
        this.status = status;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTemplateName() { return templateName; }
    public void setTemplateName(String templateName) { this.templateName = templateName; }

    public Boolean getAllowTheme() { return allowTheme; }
    public void setAllowTheme(Boolean allowTheme) { this.allowTheme = allowTheme; }

    public Boolean getAllowIcons() { return allowIcons; }
    public void setAllowIcons(Boolean allowIcons) { this.allowIcons = allowIcons; }

    public Boolean getAllowWallpaper() { return allowWallpaper; }
    public void setAllowWallpaper(Boolean allowWallpaper) { this.allowWallpaper = allowWallpaper; }

    public Boolean getAllowWidgets() { return allowWidgets; }
    public void setAllowWidgets(Boolean allowWidgets) { this.allowWidgets = allowWidgets; }

    public List<String> getRequiredWidgets() { return requiredWidgets; }
    public void setRequiredWidgets(List<String> requiredWidgets) { this.requiredWidgets = requiredWidgets; }

    public Integer getMaxDuration() { return maxDuration; }
    public void setMaxDuration(Integer maxDuration) { this.maxDuration = maxDuration; }

    public Map<String,Object> getConfiguration() { return configuration; }
    public void setConfiguration(Map<String,Object> configuration) { this.configuration = configuration; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
