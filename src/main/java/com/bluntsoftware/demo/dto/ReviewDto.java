package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {

	private String id;
	private String userId;
	private String userName;
	private Integer rating;
	private String title;
	private String content;
	private String createdAt;
	private Boolean verifiedPurchase;
}