package com.bluntsoftware.demo.mapping;

import com.bluntsoftware.demo.dto.ImageDto;
import com.bluntsoftware.demo.model.Image;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ImageMapper {
    ImageMapper MAPPER = Mappers.getMapper( ImageMapper.class );

    Image imageDtoToImage(ImageDto employeeDto);
    ImageDto imageToImageDto(Image employee);
}
