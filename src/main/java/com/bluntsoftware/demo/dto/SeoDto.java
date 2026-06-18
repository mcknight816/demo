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
public class SeoDto {

	private String metaTitle;
	private String metaDescription;
	private List<String> keywords;
	private String canonicalUrl;
}