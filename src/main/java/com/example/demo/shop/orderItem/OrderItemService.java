package com.example.demo.shop.orderItem;

import com.example.demo.shop.orderItem.dto.OrderItemRequestDto;
import com.example.demo.shop.orderItem.dto.OrderItemResponseDto;
import com.example.demo.shop.orderItem.dto.OrderItemUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderItemService {
   Page<OrderItemResponseDto> getAllOrderItem(OrderItemFilterParams filterParams, Pageable pageable);

   OrderItemEntity getOrderItem(Long id);

   OrderItemResponseDto getById(Long id);

   OrderItemResponseDto createOrderItem(OrderItemRequestDto requestDto);

   OrderItemResponseDto updateOrderItem(Long id, OrderItemUpdateRequestDto updateRequestDto);

   void deleteOrderItem(Long id);
}
