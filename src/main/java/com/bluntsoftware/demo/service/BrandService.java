package com.bluntsoftware.demo.service;

import com.bluntsoftware.demo.model.Brand;
import com.bluntsoftware.demo.repository.BrandRepo;
import org.springframework.stereotype.Service;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Slf4j
@Service
public class BrandService{

  private final BrandRepo repo;

  public BrandService(BrandRepo repo) {
    this.repo = repo;
  }

  public  Brand save(Brand item) {
    return repo.save(item);
  }

  public void deleteById(String id) {
      repo.deleteById(id);
  }

  public Optional<Brand> findById(String id) {
    return repo.findById(id);
  }

  public Iterable<Brand> findAll() {
    return repo.findAll();
  }

  public Page<Brand> search(String term,Pageable pageable) {
    log.info("create a filter in repo for search term {}",term);
    return repo.findAll(pageable);
  }
}
