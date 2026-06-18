package com.bluntsoftware.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bluntsoftware.demo.model.Child;
import org.springframework.stereotype.Repository;

@Repository
public interface ChildRepo extends MongoRepository<Child, String> {
}