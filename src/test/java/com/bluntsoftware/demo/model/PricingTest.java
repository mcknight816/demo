package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class PricingTest {

  @Test
  void shouldCreatePricing(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Pricing.class));
  }

  @Test
  void shouldBuildPricing(){
    Assertions.assertNotNull(Pricing.builder().build());
  }
}
