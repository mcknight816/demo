package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryDto {

	private Boolean inStock;
	private Integer quantity;
	private Integer reservedQuantity;
	private String warehouseId;
	private String stockStatus;
	private Integer lowStockThreshold;
	private Integer reorderLevel;
}