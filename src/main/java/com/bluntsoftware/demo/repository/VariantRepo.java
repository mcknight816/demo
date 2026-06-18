package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Variant;
import org.springframework.stereotype.Repository;

@Repository
public interface VariantRepo extends MongoRepository<Variant, String> {
}