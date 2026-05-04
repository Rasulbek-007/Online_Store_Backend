package com.example.demo.shop.order;

import com.example.demo.shop.order.dto.OrderRequestDto;
import com.example.demo.shop.order.dto.OrderResponseDto;
import com.example.demo.shop.order.dto.OrderUpdateRequestDto;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{
  private final OrderRepository repository;
  private final OrderMapper mapper;

  @Override
  public Page<OrderResponseDto> getAllOrder(OrderFilterParams filterParams, Pageable pageable) {
    return repository.findAllOrder(filterParams,pageable);
  }

  @Override
  public OrderEntity getOrder(Long id) {
    return repository.findByIdAndDeletedAtIsNull(id).orElseThrow(()->
        new RuntimeException("Order not found with id{]"+id));
  }

  @Override
  public OrderResponseDto getById(Long id) {
    var order = getOrder(id);
    return mapper.toDto(repository.save(order));
  }

  @Override
  public OrderResponseDto createOrder(OrderRequestDto requestDto) {
    var order = mapper.toEntity(requestDto);
    return mapper.toDto(repository.save(order));
  }

  @Override
  public OrderResponseDto updateOrder(Long id, OrderUpdateRequestDto updateRequestDto) {
    var order = getOrder(id);
    mapper.partialUpdate(order,updateRequestDto);
    return mapper.toDto(repository.save(order));
  }

  @Override
  public void deleteOrder(Long id) {
   var order = getOrder(id);
   order.setDeletedAt(LocalDateTime.now());
   repository.save(order);
  }
}
