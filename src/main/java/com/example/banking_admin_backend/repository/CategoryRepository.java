package com.example.banking_admin_backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_admin_backend.model.Category;

import java.util.Optional;
import java.util.List;

@Repository
public interface CategoryRepository extends MongoRepository<Category,String> {
    Optional<Category> findByName(String name);
    List<Category> findAllByOrderByDisplayOrder();
    List<Category> findByIsActiveOrderByDisplayOrder(Boolean isActive);
}
