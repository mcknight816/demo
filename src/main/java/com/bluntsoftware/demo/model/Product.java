package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document
public class Product {

	@Id
	private String id;
	private String sku;
	private String name;
	private String slug;
	private String description;
	private String shortDescription;
	private String status;
	private String type;
	private Brand brand;
	private Category category;
	private Pricing pricing;
	private Inventory inventory;
	private List<Image> images;
	private List<Variant> variants;
	private Specifications specifications;
	private Ratings ratings;
	private List<Review> reviews;
	private Shipping shipping;
	private Seo seo;
	private List<RelatedProduct> relatedProducts;
	private List<String> tags;
	private Metadata metadata;
	private List<Attribute> attributes;
}