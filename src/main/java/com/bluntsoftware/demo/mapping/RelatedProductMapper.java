package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.RelatedProductDto;
import com.bluntsoftware.demo.model.RelatedProduct;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RelatedProductMapper {
    RelatedProductMapper MAPPER = Mappers.getMapper( RelatedProductMapper.class );

    RelatedProduct relatedProductDtoToRelatedProduct(RelatedProductDto employeeDto);
    RelatedProductDto relatedProductToRelatedProductDto(RelatedProduct employee);
}
