package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class MemoryTest {

  @Test
  void shouldCreateMemory(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Memory.class));
  }

  @Test
  void shouldBuildMemory(){
    Assertions.assertNotNull(Memory.builder().build());
  }
}
