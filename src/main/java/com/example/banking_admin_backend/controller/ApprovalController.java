package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.dto.ApprovalRequest;
import com.example.banking_admin_backend.model.PublishedAsset;
import com.example.banking_admin_backend.service.ApprovalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RestController
@RequestMapping("/approvals")
@Slf4j
public class ApprovalController {
 
 @Autowired
 private ApprovalService approvalService;
 
 // Get pending requests (for approvals_page.dart)
 @GetMapping("/pending")
 public ResponseEntity<List<PublishedAsset>> getPendingRequests() {
     List<PublishedAsset> pending = approvalService.getPendingApprovals();
     return ResponseEntity.ok(pending);
 }
 
 // Approve asset (matches "Approve" button in Flutter)
 @PostMapping("/{assetId}/approve")
 public ResponseEntity<PublishedAsset> approveAsset(
         @PathVariable String assetId,
         @RequestBody ApprovalRequest request,
         @RequestHeader("X-Admin-Id") String adminId) {
     
     PublishedAsset approvedAsset = approvalService.approveAsset(assetId, request, adminId);
     return ResponseEntity.ok(approvedAsset);
 }
 
 // Reject asset (matches "Reject" button in Flutter)
 @PostMapping("/{assetId}/reject")
 public ResponseEntity<PublishedAsset> rejectAsset(
         @PathVariable String assetId,
         @RequestBody ApprovalRequest request,
         @RequestHeader("X-Admin-Id") String adminId) {
     
     PublishedAsset rejectedAsset = approvalService.rejectAsset(assetId, request, adminId);
     return ResponseEntity.ok(rejectedAsset);
 }
}

