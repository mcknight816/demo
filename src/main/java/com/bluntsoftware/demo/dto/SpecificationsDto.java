package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpecificationsDto {

	private DisplayDto display;
	private ProcessorDto processor;
	private MemoryDto memory;
	private CameraDto camera;
	private BatteryDto battery;
}