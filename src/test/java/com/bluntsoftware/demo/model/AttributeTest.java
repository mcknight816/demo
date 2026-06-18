package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class AttributeTest {

  @Test
  void shouldCreateAttribute(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Attribute.class));
  }

  @Test
  void shouldBuildAttribute(){
    Assertions.assertNotNull(Attribute.builder().build());
  }
}
