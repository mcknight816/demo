package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Image;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepo extends MongoRepository<Image, String> {
}