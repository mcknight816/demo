package com.bluntsoftware.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingsDto {

	private Double averageRating;
	private Integer totalReviews;
	private RatingDistributionDto ratingDistribution;
}