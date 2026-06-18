package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImageDto {

	private String id;
	private String url;
	private String alt;
	private Integer width;
	private Integer height;
	private Boolean isPrimary;
}