package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class ReviewTest {

  @Test
  void shouldCreateReview(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Review.class));
  }

  @Test
  void shouldBuildReview(){
    Assertions.assertNotNull(Review.builder().build());
  }
}
