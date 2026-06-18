package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class CameraTest {

  @Test
  void shouldCreateCamera(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Camera.class));
  }

  @Test
  void shouldBuildCamera(){
    Assertions.assertNotNull(Camera.builder().build());
  }
}
