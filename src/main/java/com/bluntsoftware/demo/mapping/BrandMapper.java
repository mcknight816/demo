package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.BrandDto;
import com.bluntsoftware.demo.model.Brand;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BrandMapper {
    BrandMapper MAPPER = Mappers.getMapper( BrandMapper.class );

    Brand brandDtoToBrand(BrandDto employeeDto);
    BrandDto brandToBrandDto(Brand employee);
}
