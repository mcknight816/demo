package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class ProcessorTest {

  @Test
  void shouldCreateProcessor(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Processor.class));
  }

  @Test
  void shouldBuildProcessor(){
    Assertions.assertNotNull(Processor.builder().build());
  }
}
