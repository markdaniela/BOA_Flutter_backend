package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.model.*;
import com.example.banking_admin_backend.dto.PublishAssetRequest;

import com.example.banking_admin_backend.service.AssetManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/assets")
@Slf4j
public class AssetManagementController {
 
 @Autowired
 private AssetManagementService assetManagementService;
 
 // Get categories and subcategories (for Flutter dropdowns)
 @GetMapping("/categories")
 public ResponseEntity<Map<String, List<String>>> getCategories() {
     Map<String, List<String>> categories = assetManagementService.getCategorySubcategoryMap();
     return ResponseEntity.ok(categories);
 }
 
 // Get icons by subcategory
 @GetMapping("/icons/{subcategory}")
 public ResponseEntity<List<Icon>> getIconsBySubcategory(@PathVariable String subcategory) {
     List<Icon> icons = assetManagementService.getIconsBySubcategory(subcategory);
     return ResponseEntity.ok(icons);
 }
 
 // Get widgets by subcategory
 @GetMapping("/widgets/{subcategory}")
 public ResponseEntity<List<Widget>> getWidgetsBySubcategory(@PathVariable String subcategory) {
     List<Widget> widgets = assetManagementService.getWidgetsBySubcategory(subcategory);
     return ResponseEntity.ok(widgets);
 }
 
 // Get all themes
 @GetMapping("/themes")
 public ResponseEntity<List<Theme>> getAllThemes() {
     List<Theme> themes = assetManagementService.getAllActiveThemes();
     return ResponseEntity.ok(themes);
 }
 
 // PUBLISH ASSET (Core endpoint matching Flutter "Publish" button)
 @PostMapping("/publish")
 public ResponseEntity<PublishedAsset> publishAsset(
         @RequestBody PublishAssetRequest request,
         @RequestHeader("X-Admin-Id") String adminId) {
     
     log.info("Publishing asset: {} for user: {}", request.getAssetType(), request.getUserId());
     
     PublishedAsset publishedAsset = assetManagementService.publishAsset(request, adminId);
     return ResponseEntity.ok(publishedAsset);
 }
 
 // Get published assets (for right panel in Flutter)
 @GetMapping("/published")
 public ResponseEntity<List<PublishedAsset>> getPublishedAssets() {
     List<PublishedAsset> assets = assetManagementService.getPendingApprovals();
     return ResponseEntity.ok(assets);
 }
 
 // Get pending approvals
 @GetMapping("/pending")
 public ResponseEntity<List<PublishedAsset>> getPendingApprovals() {
     List<PublishedAsset> pending = assetManagementService.getPendingApprovals();
     return ResponseEntity.ok(pending);
 }
}
