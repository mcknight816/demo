package com.bluntsoftware.demo.service;

import com.bluntsoftware.demo.model.Child;
import com.bluntsoftware.demo.repository.ChildRepo;
import org.springframework.stereotype.Service;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Slf4j
@Service
public class ChildService{

  private final ChildRepo repo;

  public ChildService(ChildRepo repo) {
    this.repo = repo;
  }

  public  Child save(Child item) {
    return repo.save(item);
  }

  public void deleteById(String id) {
      repo.deleteById(id);
  }

  public Optional<Child> findById(String id) {
    return repo.findById(id);
  }

  public Iterable<Child> findAll() {
    return repo.findAll();
  }

  public Page<Child> search(String term,Pageable pageable) {
    log.info("create a filter in repo for search term {}",term);
    return repo.findAll(pageable);
  }
}
