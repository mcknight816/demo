package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Review;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepo extends MongoRepository<Review, String> {
}