package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class DisplayTest {

  @Test
  void shouldCreateDisplay(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Display.class));
  }

  @Test
  void shouldBuildDisplay(){
    Assertions.assertNotNull(Display.builder().build());
  }
}
