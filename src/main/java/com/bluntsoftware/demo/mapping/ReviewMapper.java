package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.ReviewDto;
import com.bluntsoftware.demo.model.Review;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ReviewMapper {
    ReviewMapper MAPPER = Mappers.getMapper( ReviewMapper.class );

    Review reviewDtoToReview(ReviewDto employeeDto);
    ReviewDto reviewToReviewDto(Review employee);
}
