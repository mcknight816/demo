package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VariantDto {

	private String id;
	private String sku;
	private String name;
	private Double price;
	private Integer stockQuantity;
	private List<AttributeDto> attributes;
}