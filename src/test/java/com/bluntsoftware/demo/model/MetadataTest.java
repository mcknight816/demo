package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class MetadataTest {

  @Test
  void shouldCreateMetadata(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Metadata.class));
  }

  @Test
  void shouldBuildMetadata(){
    Assertions.assertNotNull(Metadata.builder().build());
  }
}
