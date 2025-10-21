package com.example.banking_admin_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;

@Document(collection = "themes")
public class Theme {
    
    @Id
    private String id;
    
    private String name;
    private String colorCode;
    private Double colorValue;  // ✅ FIXED: Changed from Long to Double
    private String description;
    private Boolean isPreset;
    private Integer displayOrder;
    
    @Indexed
    private Boolean isActive;
    
    private LocalDateTime createdAt;

    public Theme() {}

    public Theme(String id, String name, String colorCode, Double colorValue,
                 String description, Boolean isPreset, Integer displayOrder,
                 Boolean isActive, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.colorCode = colorCode;
        this.colorValue = colorValue;
        this.description = description;
        this.isPreset = isPreset;
        this.displayOrder = displayOrder;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getColorCode() { return colorCode; }
    public void setColorCode(String colorCode) { this.colorCode = colorCode; }

    public Double getColorValue() { return colorValue; }
    public void setColorValue(Double colorValue) { this.colorValue = colorValue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getIsPreset() { return isPreset; }
    public void setIsPreset(Boolean isPreset) { this.isPreset = isPreset; }

    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
