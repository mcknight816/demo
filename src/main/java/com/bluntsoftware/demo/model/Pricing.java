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
public class Pricing {

	private BasePrice basePrice;
	private SalePrice salePrice;
	private Integer discountPercentage;
	private List<PriceHistory> priceHistory;
	private Boolean taxIncluded;
}