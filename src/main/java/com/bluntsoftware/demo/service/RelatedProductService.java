package com.bluntsoftware.demo.service;

import com.bluntsoftware.demo.model.RelatedProduct;
import com.bluntsoftware.demo.repository.RelatedProductRepo;
import org.springframework.stereotype.Service;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Slf4j
@Service
public class RelatedProductService{

  private final RelatedProductRepo repo;

  public RelatedProductService(RelatedProductRepo repo) {
    this.repo = repo;
  }

  public  RelatedProduct save(RelatedProduct item) {
    return repo.save(item);
  }

  public void deleteById(String id) {
      repo.deleteById(id);
  }

  public Optional<RelatedProduct> findById(String id) {
    return repo.findById(id);
  }

  public Iterable<RelatedProduct> findAll() {
    return repo.findAll();
  }

  public Page<RelatedProduct> search(String term,Pageable pageable) {
    log.info("create a filter in repo for search term {}",term);
    return repo.findAll(pageable);
  }
}
