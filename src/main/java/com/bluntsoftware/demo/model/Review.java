package com.bluntsoftware.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document
public class Review {

	@Id
	private String id;
	private String userId;
	private String userName;
	private Integer rating;
	private String title;
	private String content;
	private String createdAt;
	private Boolean verifiedPurchase;
}