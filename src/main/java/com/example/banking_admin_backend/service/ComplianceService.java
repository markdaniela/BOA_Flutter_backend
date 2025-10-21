package com.example.banking_admin_backend.service;

import org.bson.types.ObjectId;
import com.example.banking_admin_backend.dto.ComplianceCheckRequest;
import com.example.banking_admin_backend.model.ComplianceReport;
import com.example.banking_admin_backend.repository.ComplianceReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ComplianceService {
    
    @Autowired
    private ComplianceReportRepository complianceReportRepository;
    
    @Autowired
    private AuditService auditService;
    
    @Value("#{'${biy.compliance.checks}'.split(',')}")
    private List<String> complianceChecks;

    // Run compliance check (matches compliance_checker_page.dart)
    public ComplianceReport runComplianceCheck(ComplianceCheckRequest req) {
        log.info("Running compliance check for submission: {}", req.getSubmissionId());
        
        // ✅ FIXED: Convert String assetId to ObjectId
        ObjectId assetIdObj = new ObjectId(req.getAssetId());
        
        // Mock compliance check logic
        Map<String, Object> checks = new HashMap<>();
        checks.put("securityCheck", "PASS");
        checks.put("dataPrivacyCheck", "PASS");
        checks.put("regulatoryCheck", "PASS");
        
        ComplianceReport report = new ComplianceReport();
        report.setSubmissionId(req.getSubmissionId());
        report.setAssetId(assetIdObj);  // Use ObjectId here
        report.setAssetType(req.getAssetType());
        report.setUserId(req.getUserId());
        report.setResult("PASS");
        report.setViolations(List.of());
        report.setComplianceChecks(checks);
        report.setTimestamp(LocalDateTime.now());
        report.setDetails("All compliance checks passed successfully");
        report.setRiskLevel("LOW");
        
        ComplianceReport saved = complianceReportRepository.save(report);
        
        // Log audit
        auditService.logAction("COMPLIANCE_CHECK", "compliance_reports", 
            saved.getId(), req.getUserId(),
            Map.of("result", saved.getResult(), "submissionId", req.getSubmissionId()),
            "SUCCESS");
        
        log.info("Compliance check completed for submission: {} with result: {}", 
            req.getSubmissionId(), saved.getResult());
        
        return saved;
    }

    public List<ComplianceReport> getComplianceReports() {
        return complianceReportRepository.findAllByOrderByTimestampDesc();
    }

    // ✅ FIXED: Added ObjectId conversion and validation
    public List<ComplianceReport> getReportsByAsset(String assetId) {
        // Validate ObjectId format
        if (!ObjectId.isValid(assetId)) {
            throw new IllegalArgumentException("Invalid asset ID format: " + assetId);
        }
        ObjectId assetIdObj = new ObjectId(assetId);
        return complianceReportRepository.findByAssetId(assetIdObj);
    }

    public List<ComplianceReport> getReportsByAssetType(String assetType) {
        return complianceReportRepository.findByAssetType(assetType);
    }

    public List<ComplianceReport> getReportsByResult(String result) {
        return complianceReportRepository.findByResult(result);
    }

    public List<ComplianceReport> getReportsByUser(String userId) {
        return complianceReportRepository.findByUserId(userId);
    }
}
