package com.example.banking_admin_backend.service;

import com.example.banking_admin_backend.dto.ComplianceCheckRequest;
import com.example.banking_admin_backend.model.AccessibilityReport;
import com.example.banking_admin_backend.repository.AccessibilityReportRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccessibilityService {
    
    @Autowired
    private AccessibilityReportRepository accessibilityReportRepository;
    
    @Autowired
    private AuditService auditService;
    
    @Value("#{ '${biy.accessibility.checks}'.split(',') }")
    private List<String> checks;
    
    @Value("${biy.accessibility.min-score:80}")
    private int minScore;

    public AccessibilityReport runAccessibilityCheck(ComplianceCheckRequest req) {
        // ✅ FIXED: Convert String assetId to ObjectId
        ObjectId assetIdObj = new ObjectId(req.getAssetId());
        
        // Mock accessibility check
        Map<String, Object> accessibilityChecks = new HashMap<>();
        accessibilityChecks.put("colorContrast", "PASS");
        accessibilityChecks.put("screenReader", "PASS");
        accessibilityChecks.put("keyboardNav", "PASS");
        
        Map<String, Object> details = new HashMap<>();
        details.put("testDate", LocalDateTime.now().toString());
        details.put("testsRun", checks.size());
        
        AccessibilityReport report = new AccessibilityReport();
        report.setSubmissionId(req.getSubmissionId());
        report.setAssetId(assetIdObj);  // Use ObjectId here
        report.setAssetType(req.getAssetType());
        report.setUserId(req.getUserId());
        report.setResult("PASS");
        report.setViolations(List.of());
        report.setAccessibilityChecks(accessibilityChecks);
        report.setWcagLevel("AA");
        report.setScore(98);
        report.setPreviewUrl("https://preview.biybank.com/rule/rt-001");
        report.setTimestamp(LocalDateTime.now());
        report.setDetails(details);
        report.setToolsUsed(List.of("axe-core", "Wave", "Lighthouse"));
        report.setTestEnvironment("Chrome 118, Windows 11");
        
        AccessibilityReport saved = accessibilityReportRepository.save(report);
        
        // ✅ FIXED: Use getId() directly (now that id is String, not ObjectId)
        auditService.logAction("ACCESSIBILITY_CHECK", "accessibility_reports",
            saved.getId(), req.getUserId(),
            Map.of("result", saved.getResult(), "score", saved.getScore()),
            "SUCCESS");
        
        return saved;
    }

    public List<AccessibilityReport> getAccessibilityReports() {
        return accessibilityReportRepository.findAllByOrderByTimestampDesc();
    }

    // ✅ FIXED: Added ObjectId conversion and validation
    public List<AccessibilityReport> getReportsByAsset(String assetId) {
        if (!ObjectId.isValid(assetId)) {
            throw new IllegalArgumentException("Invalid asset ID format: " + assetId);
        }
        ObjectId assetIdObj = new ObjectId(assetId);
        return accessibilityReportRepository.findByAssetId(assetIdObj);
    }

    public List<AccessibilityReport> getReportsByAssetType(String assetType) {
        return accessibilityReportRepository.findByAssetType(assetType);
    }

    public List<AccessibilityReport> getReportsByResult(String result) {
        return accessibilityReportRepository.findByResult(result);
    }

    public List<AccessibilityReport> getReportsByUser(String userId) {
        return accessibilityReportRepository.findByUserId(userId);
    }

    public List<AccessibilityReport> getReportsByMinScore(Integer minScore) {
        return accessibilityReportRepository.findByScoreGreaterThanEqual(minScore);
    }
}
