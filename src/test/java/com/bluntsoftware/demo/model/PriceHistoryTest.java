package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class PriceHistoryTest {

  @Test
  void shouldCreatePriceHistory(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(PriceHistory.class));
  }

  @Test
  void shouldBuildPriceHistory(){
    Assertions.assertNotNull(PriceHistory.builder().build());
  }
}
