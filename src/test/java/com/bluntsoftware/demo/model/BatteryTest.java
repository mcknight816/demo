package com.bluntsoftware.demo.model;

import org.jeasy.random.EasyRandom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Scope;

@Scope("test")
class BatteryTest {

  @Test
  void shouldCreateBattery(){
    EasyRandom generator = new EasyRandom();
    Assertions.assertNotNull(generator.nextObject(Battery.class));
  }

  @Test
  void shouldBuildBattery(){
    Assertions.assertNotNull(Battery.builder().build());
  }
}
