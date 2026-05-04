package com.example.demo.shop.category;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

import com.example.demo.shop.category.dto.CategoryRequestDto;
import com.example.demo.shop.category.dto.CategoryResponseDto;
import com.example.demo.shop.category.dto.CategoryUpdateRequestDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = SPRING)
public interface CategoryMapper {
   CategoryEntity toEntity(CategoryRequestDto requestDto);
   CategoryResponseDto toDto(CategoryEntity entity);

   @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void partialUpdate(@MappingTarget CategoryEntity entity, CategoryUpdateRequestDto updateRequestDto);
}
