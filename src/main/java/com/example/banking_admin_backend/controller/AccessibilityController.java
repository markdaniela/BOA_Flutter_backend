package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.dto.ComplianceCheckRequest;
import com.example.banking_admin_backend.model.AccessibilityReport;
import com.example.banking_admin_backend.service.AccessibilityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accessibility")
public class AccessibilityController {

    @Autowired
    private AccessibilityService accessibilityService;

    @PostMapping("/check")
    public ResponseEntity<AccessibilityReport> runCheck(@RequestBody ComplianceCheckRequest req){
        try {
            AccessibilityReport result=accessibilityService.runAccessibilityCheck(req);
            return ResponseEntity.ok(result);
        } catch(Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/reports")
    public ResponseEntity<List<AccessibilityReport>> getReports(){
        return ResponseEntity.ok(accessibilityService.getAccessibilityReports());
    }

    @GetMapping("/reports/asset/{assetId}")
    public ResponseEntity<List<AccessibilityReport>> getReportsByAsset(
            @PathVariable String assetId) {
        List<AccessibilityReport> list = accessibilityService.getReportsByAsset(assetId);
        return ResponseEntity.ok(list);
    }

}
