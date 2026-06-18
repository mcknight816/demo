package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.CategoryDto;
import com.bluntsoftware.demo.model.Category;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CategoryMapper {
    CategoryMapper MAPPER = Mappers.getMapper( CategoryMapper.class );

    Category categoryDtoToCategory(CategoryDto employeeDto);
    CategoryDto categoryToCategoryDto(Category employee);
}
