package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class BrandTest {

  @Test
  void shouldCreateBrand(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Brand.class));
  }

  @Test
  void shouldBuildBrand(){
    Assertions.assertNotNull(Brand.builder().build());
  }
}
