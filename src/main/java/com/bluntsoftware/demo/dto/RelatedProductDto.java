package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RelatedProductDto {

	private String id;
	private String sku;
	private String name;
	private Double price;
	private String imageUrl;
}