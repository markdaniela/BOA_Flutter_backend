package com.example.banking_admin_backend.repository;
import org.bson.types.ObjectId;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.ComplianceReport;

import java.util.Optional;
import java.util.List;

@Repository
public interface ComplianceReportRepository extends MongoRepository<ComplianceReport,ObjectId> {
    Optional<ComplianceReport> findBySubmissionId(String submissionId);
    List<ComplianceReport> findByAssetType(String assetType);
    List<ComplianceReport> findByResult(String result);
    List<ComplianceReport> findByUserId(String userId);
    List<ComplianceReport> findAllByOrderByTimestampDesc();
	List<ComplianceReport> findByAssetId(ObjectId assetId);
}
