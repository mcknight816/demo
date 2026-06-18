package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.RelatedProduct;
import org.springframework.stereotype.Repository;

@Repository
public interface RelatedProductRepo extends MongoRepository<RelatedProduct, String> {
}