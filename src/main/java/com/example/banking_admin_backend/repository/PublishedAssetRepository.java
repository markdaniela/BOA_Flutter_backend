package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.PublishedAsset;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PublishedAssetRepository extends MongoRepository<PublishedAsset,String> {
    List<PublishedAsset> findByUserIdAndStatus(String userId,String status);
    List<PublishedAsset> findByStatus(String status);
    List<PublishedAsset> findByAssetType(String assetType);
    List<PublishedAsset> findByUserIdAndAssetType(String userId,String assetType);
    @Query("{'status':'PENDING_APPROVAL','assetType':{$in:['RULE','AGENTX']}}")
    List<PublishedAsset> findPendingComplianceItems();
    @Query("{'publishedBy':?0,'publishedAt':{$gte:?1}}")
    List<PublishedAsset> findRecentPublishedAssets(String publishedBy,LocalDateTime since);
    List<PublishedAsset> findAllByOrderByPublishedAtDesc();
}
