package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class RatingDistributionTest {

  @Test
  void shouldCreateRatingDistribution(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(RatingDistribution.class));
  }

  @Test
  void shouldBuildRatingDistribution(){
    Assertions.assertNotNull(RatingDistribution.builder().build());
  }
}
