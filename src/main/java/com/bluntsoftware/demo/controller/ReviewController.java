package com.bluntsoftware.demo.controller;

import com.bluntsoftware.demo.model.Review;
import com.bluntsoftware.demo.dto.ReviewDto;
import com.bluntsoftware.demo.mapping.ReviewMapper;
import com.bluntsoftware.demo.service.ReviewService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/rest")
public class ReviewController {

  private final ReviewService service;

  public ReviewController(ReviewService service) {
    this.service = service;
  }

  @PostMapping(value="/review",produces = MediaType.APPLICATION_JSON_VALUE)
  public ReviewDto save(@RequestBody ReviewDto dto){
        return ReviewMapper.MAPPER.reviewToReviewDto(this.service.save(ReviewMapper.MAPPER.reviewDtoToReview(dto)));
  }

  @GetMapping(value = "/review/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
  public Optional<ReviewDto> findById(@PathVariable("id") String id ){
    return this.service.findById(String.valueOf(id)).map(ReviewMapper.MAPPER::reviewToReviewDto);
  }

  @GetMapping(value = "/review",produces = MediaType.APPLICATION_JSON_VALUE)
  public Iterable<ReviewDto> findAll(){
    return StreamSupport.stream(this.service.findAll().spliterator(),true)
        .map(ReviewMapper.MAPPER::reviewToReviewDto).collect(Collectors.toList());
  }

  @DeleteMapping(value = "/review/{id}")
  public void deleteById(@PathVariable("id") String id ){
   this.service.deleteById(String.valueOf(id));
  }

  @ResponseBody
  @GetMapping(value = {"/review/search"}, produces = { "application/json" })
  public Page<Review> search(@RequestParam(value = "term",  defaultValue = "") String searchTerm,
                             @RequestParam(value = "page",  defaultValue = "0") Integer page,
                             @RequestParam(value = "limit", defaultValue = "50") Integer limit){
    return this.service.search(searchTerm,PageRequest.of(page,limit));
  }
}
