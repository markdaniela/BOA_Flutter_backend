package com.example.banking_admin_backend.service;

import com.example.banking_admin_backend.model.PublishedAsset;
import com.example.banking_admin_backend.repository.PublishedAssetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;


@Service
public class CustomerService {

    @Autowired
    private PublishedAssetRepository publishedAssetRepository;

    @Autowired
    private AuditService auditService;

    public List<PublishedAsset> getCustomerAssets(String userId){
        List<PublishedAsset> list=publishedAssetRepository.findByUserIdAndStatus(userId,"APPROVED");
        auditService.logAction("VIEW_ASSIGNED_ASSETS","published_assets",null,userId,Map.of("count",list.size()),"SUCCESS");
        return list;
    }

    public List<PublishedAsset> getCustomerAssetsByType(String userId,String type){
        return getCustomerAssets(userId).stream()
                .filter(a->type.equalsIgnoreCase(a.getAssetType()))
                .collect(Collectors.toList());
    }
}
