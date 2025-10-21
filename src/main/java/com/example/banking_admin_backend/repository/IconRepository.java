package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.Icon;

import java.util.List;

@Repository
public interface IconRepository extends MongoRepository<Icon,String> {
    List<Icon> findBySubcategoryAndIsActive(String subcategory, Boolean isActive);
    List<Icon> findByCategoryAndIsActive(String category, Boolean isActive);
    List<Icon> findByIsActiveOrderByDisplayOrder(Boolean isActive);
    List<Icon> findByCategoryIdAndSubcategory(String categoryId, String subcategory);
}
