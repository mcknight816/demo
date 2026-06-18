package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipping {

	private Boolean freeShipping;
	private Double shippingWeight;
	private Dimensions dimensions;
	private String shippingClass;
	private List<Integer> estimatedDeliveryDays;
}