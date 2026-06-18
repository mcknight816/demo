package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.ProductDto;
import com.bluntsoftware.demo.model.Product;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProductMapper {
    ProductMapper MAPPER = Mappers.getMapper( ProductMapper.class );

    Product productDtoToProduct(ProductDto employeeDto);
    ProductDto productToProductDto(Product employee);
}
