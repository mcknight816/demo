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
public class ProductDto {

	private String id;
	private String sku;
	private String name;
	private String slug;
	private String description;
	private String shortDescription;
	private String status;
	private String type;
	private BrandDto brand;
	private CategoryDto category;
	private PricingDto pricing;
	private InventoryDto inventory;
	private List<ImageDto> images;
	private List<VariantDto> variants;
	private SpecificationsDto specifications;
	private RatingsDto ratings;
	private List<ReviewDto> reviews;
	private ShippingDto shipping;
	private SeoDto seo;
	private List<RelatedProductDto> relatedProducts;
	private List<String> tags;
	private MetadataDto metadata;
	private List<AttributeDto> attributes;
}