package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.ChildDto;
import com.bluntsoftware.demo.model.Child;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ChildMapper {
    ChildMapper MAPPER = Mappers.getMapper( ChildMapper.class );

    Child childDtoToChild(ChildDto employeeDto);
    ChildDto childToChildDto(Child employee);
}
