package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class RelatedProductTest {

  @Test
  void shouldCreateRelatedProduct(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(RelatedProduct.class));
  }

  @Test
  void shouldBuildRelatedProduct(){
    Assertions.assertNotNull(RelatedProduct.builder().build());
  }
}
