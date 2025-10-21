package com.example.banking_admin_backend.service;

import com.example.banking_admin_backend.dto.ApprovalRequest;

import com.example.banking_admin_backend.model.*;
import com.example.banking_admin_backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import org.bson.types.ObjectId;

@Service
@Slf4j
public class ApprovalService {
 
 @Autowired
 private PublishedAssetRepository publishedAssetRepository;
 
 @Autowired
 private ComplianceReportRepository complianceReportRepository;
 
 @Autowired
 private AccessibilityReportRepository accessibilityReportRepository;
 
 @Autowired
 private AuditService auditService;
 
 // Get pending approvals (from ApprovalController)
 public List<PublishedAsset> getPendingApprovals() {
     return publishedAssetRepository.findByStatus("PENDING_APPROVAL");
 }
 
 // Approve asset (matches approvals_page.dart workflow)
 public PublishedAsset approveAsset(String assetId, ApprovalRequest request, String adminId) {
     log.info("Approving asset: {} by admin: {}", assetId, adminId);
     
     Optional<PublishedAsset> optionalAsset = publishedAssetRepository.findById(assetId);
     if (!optionalAsset.isPresent()) {
         throw new RuntimeException("Asset not found: " + assetId);
     }
     
     PublishedAsset asset = optionalAsset.get();
     // Check if compliance is required and passed
     if ("RULE".equals(asset.getAssetType()) || "AGENTX".equals(asset.getAssetType())) {
         if (!isCompliancePassed(asset.getAssetId()) || !isAccessibilityPassed(asset.getAssetId())) {
             throw new RuntimeException("Asset failed compliance or accessibility checks");
         }
     }
     
     asset.setStatus("APPROVED");
     asset.setReviewedBy(adminId);
     asset.setReviewedAt(LocalDateTime.now());
     asset.setReviewNotes(request.getNotes());
     
     PublishedAsset approvedAsset = publishedAssetRepository.save(asset);
     
     // Log approval action
     auditService.logAction("APPROVE_ASSET", "published_assets", assetId, adminId, 
                           Map.of("previousStatus", "PENDING_APPROVAL", "newStatus", "APPROVED"), "SUCCESS");
     
     return approvedAsset;
 }
 
 // Reject asset
 public PublishedAsset rejectAsset(String assetId, ApprovalRequest request, String adminId) {
     log.info("Rejecting asset: {} by admin: {}", assetId, adminId);
     
     Optional<PublishedAsset> optionalAsset = publishedAssetRepository.findById(assetId);
     if (!optionalAsset.isPresent()) {
         throw new RuntimeException("Asset not found: " + assetId);
     }
     
     PublishedAsset asset = optionalAsset.get();
     
     asset.setStatus("REJECTED");
     asset.setReviewedBy(adminId);
     asset.setReviewedAt(LocalDateTime.now());
     asset.setReviewNotes(request.getNotes());
     
     PublishedAsset rejectedAsset = publishedAssetRepository.save(asset);
     
     // Log rejection action
     auditService.logAction("REJECT_ASSET", "published_assets", assetId, adminId,
                           Map.of("previousStatus", "PENDING_APPROVAL", "newStatus", "REJECTED", 
                                  "reason", request.getNotes()), "SUCCESS");
     
     return rejectedAsset;
 }
 
 private boolean isCompliancePassed(ObjectId assetId) {
     List<ComplianceReport> reports = complianceReportRepository.findByAssetId(assetId);
     return reports.stream().anyMatch(report -> "PASS".equals(report.getResult()));
 }
 
 private boolean isAccessibilityPassed(ObjectId assetId) {
     List<AccessibilityReport> reports = accessibilityReportRepository.findByAssetId(assetId);
     return reports.stream().anyMatch(report -> "PASS".equals(report.getResult()));
 }
}
