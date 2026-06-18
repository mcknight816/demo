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
public class ShippingDto {

	private Boolean freeShipping;
	private Double shippingWeight;
	private DimensionsDto dimensions;
	private String shippingClass;
	private List<Integer> estimatedDeliveryDays;
}