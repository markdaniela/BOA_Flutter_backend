package com.example.banking_admin_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "rule_templates")
public class RuleTemplate {
    @Id
    private String id;

    @Indexed(unique = true)
    private String templateId;

    private String name;
    private Map<String,Object> trigger;
    private List<String> actions;
    private List<String> mandatoryPins;
    private String triggerType;
    private String actionType;
    private String widgetScope;
    private List<String> allowedWidgets;
    private String durationUnits;
    private Integer minDuration;
    private Integer maxDuration;
    private Map<String,Object> paramConstraints;

    @Indexed
    private String userId;

    @Indexed
    private String status; // PENDING, ACTIVE, ...
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RuleTemplate() {}

    public RuleTemplate(String id, String templateId, String name, Map<String,Object> trigger,
                        List<String> actions, List<String> mandatoryPins,
                        String triggerType, String actionType, String widgetScope,
                        List<String> allowedWidgets, String durationUnits, Integer minDuration,
                        Integer maxDuration, Map<String,Object> paramConstraints,
                        String userId, String status, String createdBy,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.templateId = templateId;
        this.name = name;
        this.trigger = trigger;
        this.actions = actions;
        this.mandatoryPins = mandatoryPins;
        this.triggerType = triggerType;
        this.actionType = actionType;
        this.widgetScope = widgetScope;
        this.allowedWidgets = allowedWidgets;
        this.durationUnits = durationUnits;
        this.minDuration = minDuration;
        this.maxDuration = maxDuration;
        this.paramConstraints = paramConstraints;
        this.userId = userId;
        this.status = status;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTemplateId() { return templateId; }
    public void setTemplateId(String templateId) { this.templateId = templateId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Map<String,Object> getTrigger() { return trigger; }
    public void setTrigger(Map<String,Object> trigger) { this.trigger = trigger; }

    public List<String> getActions() { return actions; }
    public void setActions(List<String> actions) { this.actions = actions; }

    public List<String> getMandatoryPins() { return mandatoryPins; }
    public void setMandatoryPins(List<String> mandatoryPins) { this.mandatoryPins = mandatoryPins; }

    public String getTriggerType() { return triggerType; }
    public void setTriggerType(String triggerType) { this.triggerType = triggerType; }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getWidgetScope() { return widgetScope; }
    public void setWidgetScope(String widgetScope) { this.widgetScope = widgetScope; }

    public List<String> getAllowedWidgets() { return allowedWidgets; }
    public void setAllowedWidgets(List<String> allowedWidgets) { this.allowedWidgets = allowedWidgets; }

    public String getDurationUnits() { return durationUnits; }
    public void setDurationUnits(String durationUnits) { this.durationUnits = durationUnits; }

    public Integer getMinDuration() { return minDuration; }
    public void setMinDuration(Integer minDuration) { this.minDuration = minDuration; }

    public Integer getMaxDuration() { return maxDuration; }
    public void setMaxDuration(Integer maxDuration) { this.maxDuration = maxDuration; }

    public Map<String,Object> getParamConstraints() { return paramConstraints; }
    public void setParamConstraints(Map<String,Object> paramConstraints) { this.paramConstraints = paramConstraints; }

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
