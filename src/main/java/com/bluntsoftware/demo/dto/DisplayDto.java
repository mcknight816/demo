package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DisplayDto {

	private String size;
	private String resolution;
	private String type;
	private String refreshRate;
}