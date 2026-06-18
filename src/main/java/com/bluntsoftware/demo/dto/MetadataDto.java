package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetadataDto {

	private String createdDate;
	private String lastModified;
	private Integer version;
	private Boolean featured;
	private String publishedDate;
}