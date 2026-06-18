package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class SalePriceTest {

  @Test
  void shouldCreateSalePrice(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(SalePrice.class));
  }

  @Test
  void shouldBuildSalePrice(){
    Assertions.assertNotNull(SalePrice.builder().build());
  }
}
