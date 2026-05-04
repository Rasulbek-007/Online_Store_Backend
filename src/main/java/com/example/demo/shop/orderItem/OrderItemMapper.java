package com.example.demo.shop.orderItem;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

import com.example.demo.shop.orderItem.dto.OrderItemRequestDto;
import com.example.demo.shop.orderItem.dto.OrderItemResponseDto;
import com.example.demo.shop.orderItem.dto.OrderItemUpdateRequestDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = SPRING)
public interface OrderItemMapper {
   OrderItemEntity toEntity(OrderItemRequestDto requestDto);
   OrderItemResponseDto toDto(OrderItemEntity entity);

   @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void partialUpdate(@MappingTarget OrderItemEntity entity, OrderItemUpdateRequestDto updateRequestDto);
}
