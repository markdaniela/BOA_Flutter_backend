package com.example.banking_admin_backend.service;

import com.example.banking_admin_backend.model.*;
import com.example.banking_admin_backend.repository.*;
import com.example.banking_admin_backend.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.bson.types.ObjectId;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class AssetManagementService {
    
    @Autowired
    private PublishedAssetRepository publishedAssetRepository;
    
    @Autowired
    private IconRepository iconRepository;
    
    @Autowired
    private WidgetRepository widgetRepository;
    
    @Autowired
    private ThemeRepository themeRepository;
    
    @Autowired
    private AuditService auditService;
    
    @Autowired
    private ComplianceService complianceService;
    
    @Autowired
    private AccessibilityService accessibilityService;

    public Map<String, List<String>> getCategorySubcategoryMap() {
        Map<String, List<String>> map = new HashMap<>();
        map.put("Accounts", List.of("Checking", "Savings", "Business", "Student", "Premium"));
        map.put("Transactions", List.of("Domestic Transfer", "International Transfer", 
            "Bill Payment", "Deposit/Withdrawal", "Card Usage"));
        return map;
    }

    public List<Icon> getIconsBySubcategory(String subcategory) {
        return iconRepository.findBySubcategoryAndIsActive(subcategory, true);
    }

    public List<Widget> getWidgetsBySubcategory(String subcategory) {
        return widgetRepository.findBySubcategoryAndIsActive(subcategory, true);
    }

    public List<Theme> getAllActiveThemes() {
        return themeRepository.findByIsActiveOrderByDisplayOrder(true);
    }

    // ✅ FIXED: Convert String assetId to ObjectId
    public PublishedAsset publishAsset(PublishAssetRequest request, String adminId) {
        log.info("Publishing asset: {} for user: {}", request.getAssetType(), request.getUserId());
        
        PublishedAsset asset = new PublishedAsset();
        
        // ✅ FIXED: Convert String to ObjectId
        if (request.getAssetId() != null && !request.getAssetId().isEmpty()) {
            asset.setAssetId(new ObjectId(request.getAssetId()));
        }
        
        asset.setAssetType(request.getAssetType());
        asset.setName(request.getName());
        asset.setDetails(request.getDetails());
        asset.setUserId(request.getUserId());
        asset.setPublishedBy(adminId);
        asset.setPublishedAt(LocalDateTime.now());
        asset.setStatus("PENDING_APPROVAL");
        asset.setNotes(request.getNotes());
        
        // Initialize approval status
        Map<String, Object> approvalStatus = new HashMap<>();
        approvalStatus.put("compliance", "PENDING");
        approvalStatus.put("accessibility", "PENDING");
        asset.setApprovalStatus(approvalStatus);
        
        PublishedAsset saved = publishedAssetRepository.save(asset);
        
        // Log audit
        auditService.logAction("PUBLISH_ASSET", "published_assets", saved.getId(),
            adminId, Map.of("assetType", request.getAssetType(), 
            "targetUser", request.getUserId()), "SUCCESS");
        
        // Auto-trigger compliance and accessibility checks if RULE or AGENTX
        if ("RULE".equals(request.getAssetType()) || "AGENTX".equals(request.getAssetType())) {
            log.info("Triggering compliance and accessibility checks for {}", request.getAssetType());
            
            ComplianceCheckRequest checkReq = new ComplianceCheckRequest();
            checkReq.setSubmissionId("sub_" + saved.getId());
            checkReq.setAssetId(request.getAssetId());  // Pass as String (service will convert)
            checkReq.setAssetType(request.getAssetType());
            checkReq.setUserId(adminId);
            
            try {
                complianceService.runComplianceCheck(checkReq);
                accessibilityService.runAccessibilityCheck(checkReq);
            } catch (Exception e) {
                log.error("Error running automated checks: {}", e.getMessage());
            }
        }
        
        return saved;
    }

    public List<PublishedAsset> getPublishedAssets() {
        return publishedAssetRepository.findAllByOrderByPublishedAtDesc();
    }

    public List<PublishedAsset> getPendingApprovals() {
        return publishedAssetRepository.findByStatus("PENDING_APPROVAL");
    }

    public List<PublishedAsset> getCustomerAssets(String userId) {
        return publishedAssetRepository.findByUserIdAndStatus(userId, "APPROVED");
    }
}
