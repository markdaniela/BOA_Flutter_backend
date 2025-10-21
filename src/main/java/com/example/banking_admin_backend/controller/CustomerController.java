package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.model.PublishedAsset;
import com.example.banking_admin_backend.service.AssetManagementService;
import com.example.banking_admin_backend.service.AuditService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customer")
@Slf4j
public class CustomerController {
 
 @Autowired
 private AssetManagementService assetManagementService;
 
 @Autowired
 private AuditService auditService;
 
 // Get customer's assigned assets (for customer mobile app)
 @GetMapping("/{userId}/assets")
 public ResponseEntity<List<PublishedAsset>> getCustomerAssets(@PathVariable String userId) {
     log.info("Getting assets for customer: {}", userId);
     
     List<PublishedAsset> assets = assetManagementService.getCustomerAssets(userId);
     
     // Log asset viewing
     auditService.logAction("VIEW_ASSIGNED_ASSETS", "published_assets", null, userId,
                           Map.of("assetsCount", assets.size()), "SUCCESS");
     
     return ResponseEntity.ok(assets);
 }
 
 // Get assets by type (for customer tabs: icons, widgets, themes)
 @GetMapping("/{userId}/assets/{assetType}")
 public ResponseEntity<List<PublishedAsset>> getCustomerAssetsByType(
         @PathVariable String userId, 
         @PathVariable String assetType) {
     
     List<PublishedAsset> assets = assetManagementService.getCustomerAssets(userId)
                                     .stream()
                                     .filter(asset -> assetType.equalsIgnoreCase(asset.getAssetType()))
                                     .toList();
     
     return ResponseEntity.ok(assets);
 }
}
