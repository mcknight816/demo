package com.bluntsoftware.demo.controller;

import com.bluntsoftware.demo.model.Brand;
import com.bluntsoftware.demo.dto.BrandDto;
import com.bluntsoftware.demo.mapping.BrandMapper;
import com.bluntsoftware.demo.service.BrandService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/rest")
public class BrandController {

  private final BrandService service;

  public BrandController(BrandService service) {
    this.service = service;
  }

  @PostMapping(value="/brand",produces = MediaType.APPLICATION_JSON_VALUE)
  public BrandDto save(@RequestBody BrandDto dto){
        return BrandMapper.MAPPER.brandToBrandDto(this.service.save(BrandMapper.MAPPER.brandDtoToBrand(dto)));
  }

  @GetMapping(value = "/brand/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
  public Optional<BrandDto> findById(@PathVariable("id") String id ){
    return this.service.findById(String.valueOf(id)).map(BrandMapper.MAPPER::brandToBrandDto);
  }

  @GetMapping(value = "/brand",produces = MediaType.APPLICATION_JSON_VALUE)
  public Iterable<BrandDto> findAll(){
    return StreamSupport.stream(this.service.findAll().spliterator(),true)
        .map(BrandMapper.MAPPER::brandToBrandDto).collect(Collectors.toList());
  }

  @DeleteMapping(value = "/brand/{id}")
  public void deleteById(@PathVariable("id") String id ){
   this.service.deleteById(String.valueOf(id));
  }

  @ResponseBody
  @GetMapping(value = {"/brand/search"}, produces = { "application/json" })
  public Page<Brand> search(@RequestParam(value = "term",  defaultValue = "") String searchTerm,
                             @RequestParam(value = "page",  defaultValue = "0") Integer page,
                             @RequestParam(value = "limit", defaultValue = "50") Integer limit){
    return this.service.search(searchTerm,PageRequest.of(page,limit));
  }
}
