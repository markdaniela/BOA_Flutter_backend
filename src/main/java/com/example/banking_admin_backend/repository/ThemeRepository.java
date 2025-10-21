package com.example.banking_admin_backend.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.Theme;

import java.util.List;

@Repository
public interface ThemeRepository extends MongoRepository<Theme,String> {
    List<Theme> findByIsActiveOrderByDisplayOrder(Boolean isActive);
    List<Theme> findByIsPresetAndIsActive(Boolean isPreset, Boolean isActive);
    List<Theme> findAllByOrderByDisplayOrder();
}
