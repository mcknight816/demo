package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ratings {

	private Double averageRating;
	private Integer totalReviews;
	private RatingDistribution ratingDistribution;
}