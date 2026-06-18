package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class ChildTest {

  @Test
  void shouldCreateChild(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Child.class));
  }

  @Test
  void shouldBuildChild(){
    Assertions.assertNotNull(Child.builder().build());
  }
}
