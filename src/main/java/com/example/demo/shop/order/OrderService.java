package com.example.demo.shop.order;

import com.example.demo.shop.order.dto.OrderRequestDto;
import com.example.demo.shop.order.dto.OrderResponseDto;
import com.example.demo.shop.order.dto.OrderUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    Page<OrderResponseDto> getAllOrder(OrderFilterParams filterParams, Pageable pageable);

    OrderEntity getOrder(Long id);

    OrderResponseDto getById(Long id);

    OrderResponseDto createOrder(OrderRequestDto requestDto);

    OrderResponseDto updateOrder(Long id, OrderUpdateRequestDto updateRequestDto);

    void deleteOrder(Long id);
}
