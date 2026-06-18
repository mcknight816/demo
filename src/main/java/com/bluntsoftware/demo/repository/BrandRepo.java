package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Brand;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepo extends MongoRepository<Brand, String> {
}