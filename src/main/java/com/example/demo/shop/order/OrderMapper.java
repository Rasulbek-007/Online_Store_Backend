package com.example.demo.shop.order;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

import com.example.demo.shop.order.dto.OrderRequestDto;
import com.example.demo.shop.order.dto.OrderResponseDto;
import com.example.demo.shop.order.dto.OrderUpdateRequestDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = SPRING)
public interface OrderMapper {
  OrderEntity toEntity(OrderRequestDto requestDto);
  OrderResponseDto toDto(OrderEntity entity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void partialUpdate(@MappingTarget OrderEntity entity, OrderUpdateRequestDto updateRequestDto);
}
