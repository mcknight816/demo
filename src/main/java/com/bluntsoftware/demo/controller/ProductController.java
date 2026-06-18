package com.bluntsoftware.demo.controller;

import com.bluntsoftware.demo.model.Product;
import com.bluntsoftware.demo.dto.ProductDto;
import com.bluntsoftware.demo.mapping.ProductMapper;
import com.bluntsoftware.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/rest")
public class ProductController {

  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @PostMapping(value="/product",produces = MediaType.APPLICATION_JSON_VALUE)
  public ProductDto save(@RequestBody ProductDto dto){
        return ProductMapper.MAPPER.productToProductDto(this.service.save(ProductMapper.MAPPER.productDtoToProduct(dto)));
  }

  @GetMapping(value = "/product/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
  public Optional<ProductDto> findById(@PathVariable("id") String id ){
    return this.service.findById(String.valueOf(id)).map(ProductMapper.MAPPER::productToProductDto);
  }

  @GetMapping(value = "/product",produces = MediaType.APPLICATION_JSON_VALUE)
  public Iterable<ProductDto> findAll(){
    return StreamSupport.stream(this.service.findAll().spliterator(),true)
        .map(ProductMapper.MAPPER::productToProductDto).collect(Collectors.toList());
  }

  @DeleteMapping(value = "/product/{id}")
  public void deleteById(@PathVariable("id") String id ){
   this.service.deleteById(String.valueOf(id));
  }

  @ResponseBody
  @GetMapping(value = {"/product/search"}, produces = { "application/json" })
  public Page<Product> search(@RequestParam(value = "term",  defaultValue = "") String searchTerm,
                             @RequestParam(value = "page",  defaultValue = "0") Integer page,
                             @RequestParam(value = "limit", defaultValue = "50") Integer limit){
    return this.service.search(searchTerm,PageRequest.of(page,limit));
  }
}
