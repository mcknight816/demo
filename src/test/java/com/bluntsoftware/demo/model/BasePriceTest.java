package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class BasePriceTest {

  @Test
  void shouldCreateBasePrice(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(BasePrice.class));
  }

  @Test
  void shouldBuildBasePrice(){
    Assertions.assertNotNull(BasePrice.builder().build());
  }
}
