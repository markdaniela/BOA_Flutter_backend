package com.example.banking_admin_backend.controller;

import com.example.banking_admin_backend.dto.ComplianceCheckRequest;
import com.example.banking_admin_backend.model.ComplianceReport;
import com.example.banking_admin_backend.service.ComplianceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compliance")
public class ComplianceController {

    @Autowired
    private ComplianceService complianceService;

    @PostMapping("/check")
    public ResponseEntity<ComplianceReport> runCheck(@RequestBody ComplianceCheckRequest req){
        try {
            ComplianceReport result=complianceService.runComplianceCheck(req);
            return ResponseEntity.ok(result);
        } catch(Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/reports")
    public ResponseEntity<List<ComplianceReport>> getReports(){
        return ResponseEntity.ok(complianceService.getComplianceReports());
    }

    @GetMapping("/reports/asset/{assetId}")
    public ResponseEntity<List<ComplianceReport>> getReportsByAsset(@PathVariable String assetId){
        return ResponseEntity.ok(complianceService.getReportsByAsset(assetId));
    }
}
