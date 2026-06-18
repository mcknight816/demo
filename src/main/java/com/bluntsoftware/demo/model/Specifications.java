package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Specifications {

	private Display display;
	private Processor processor;
	private Memory memory;
	private Camera camera;
	private Battery battery;
}