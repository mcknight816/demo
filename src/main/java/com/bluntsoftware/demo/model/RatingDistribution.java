package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingDistribution {

	private Integer one;
	private Integer two;
	private Integer three;
	private Integer four;
	private Integer five;
}