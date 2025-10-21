package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.Widget;

import java.util.List;

@Repository
public interface WidgetRepository extends MongoRepository<Widget,String> {
    List<Widget> findBySubcategoryAndIsActive(String subcategory, Boolean isActive);
    List<Widget> findByCategoryAndIsActive(String category, Boolean isActive);
    List<Widget> findByIsActiveOrderByDisplayOrder(Boolean isActive);
    List<Widget> findByCategoryIdAndSubcategory(String categoryId, String subcategory);
}
