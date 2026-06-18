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
public class PricingDto {

	private BasePriceDto basePrice;
	private SalePriceDto salePrice;
	private Integer discountPercentage;
	private List<PriceHistoryDto> priceHistory;
	private Boolean taxIncluded;
}