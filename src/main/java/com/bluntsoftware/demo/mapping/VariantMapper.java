package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.VariantDto;
import com.bluntsoftware.demo.model.Variant;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface VariantMapper {
    VariantMapper MAPPER = Mappers.getMapper( VariantMapper.class );

    Variant variantDtoToVariant(VariantDto employeeDto);
    VariantDto variantToVariantDto(Variant employee);
}
