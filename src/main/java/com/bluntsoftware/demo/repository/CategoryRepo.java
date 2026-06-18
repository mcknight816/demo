package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends MongoRepository<Category, String> {
}