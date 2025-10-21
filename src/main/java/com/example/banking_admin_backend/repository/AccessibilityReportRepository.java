package com.example.banking_admin_backend.repository;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.AccessibilityReport;

@Repository
public interface AccessibilityReportRepository extends MongoRepository<AccessibilityReport,ObjectId> {
    Optional<AccessibilityReport> findBySubmissionId(String submissionId);
    List<AccessibilityReport> findByAssetId(ObjectId assetId);
    List<AccessibilityReport> findByAssetType(String assetType);
    List<AccessibilityReport> findByResult(String result);
    List<AccessibilityReport> findByUserId(String userId);
    List<AccessibilityReport> findByScoreGreaterThanEqual(Integer minScore);
    List<AccessibilityReport> findAllByOrderByTimestampDesc();
}
