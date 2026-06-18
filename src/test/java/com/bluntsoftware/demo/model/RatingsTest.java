package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class RatingsTest {

  @Test
  void shouldCreateRatings(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Ratings.class));
  }

  @Test
  void shouldBuildRatings(){
    Assertions.assertNotNull(Ratings.builder().build());
  }
}
