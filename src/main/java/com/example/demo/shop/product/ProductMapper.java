package com.example.demo.shop.product;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

import com.example.demo.shop.product.dto.ProductRequestDto;
import com.example.demo.shop.product.dto.ProductResponseDto;
import com.example.demo.shop.product.dto.ProductUpdateRequestDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = SPRING)
public interface ProductMapper {

   ProductEntity toEntity(ProductRequestDto requestDto);

   ProductResponseDto toDto(ProductEntity entity);

   @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void partialUpdate(@MappingTarget ProductEntity entity, ProductUpdateRequestDto updateRequestDto);
}
