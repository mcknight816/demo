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
public class Variant {

	@Id
	private String id;
	private String sku;
	private String name;
	private Double price;
	private Integer stockQuantity;
	private List<Attribute> attributes;
}