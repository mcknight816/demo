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
public class Seo {

	private String metaTitle;
	private String metaDescription;
	private List<String> keywords;
	private String canonicalUrl;
}