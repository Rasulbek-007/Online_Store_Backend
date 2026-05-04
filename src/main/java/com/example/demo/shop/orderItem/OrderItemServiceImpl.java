package com.example.demo.shop.orderItem;

import com.example.demo.shop.orderItem.dto.OrderItemRequestDto;
import com.example.demo.shop.orderItem.dto.OrderItemResponseDto;
import com.example.demo.shop.orderItem.dto.OrderItemUpdateRequestDto;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService{
  private final OrderItemRepository repository;
  private final OrderItemMapper mapper;

  @Override
  public Page<OrderItemResponseDto> getAllOrderItem(OrderItemFilterParams filterParams,
      Pageable pageable) {
    return repository.findAllOrderItem(filterParams,pageable);
  }

  @Override
  public OrderItemEntity getOrderItem(Long id) {
    return repository.findByIdAndDeletedAtIsNull(id).orElseThrow(()->
        new RuntimeException("OrderItem not found with id{}"+id));
  }

  @Override
  public OrderItemResponseDto getById(Long id) {
    var OrderItem = getOrderItem(id);
    return mapper.toDto(repository.save(OrderItem));
  }

  @Override
  public OrderItemResponseDto createOrderItem(OrderItemRequestDto requestDto) {
    var OrderItem = mapper.toEntity(requestDto);
    return mapper.toDto(repository.save(OrderItem));
  }

  @Override
  public OrderItemResponseDto updateOrderItem(Long id, OrderItemUpdateRequestDto updateRequestDto) {
    var OrderItem = getOrderItem(id);
    mapper.partialUpdate(OrderItem,updateRequestDto);
    return mapper.toDto(repository.save(OrderItem));
  }

  @Override
  public void deleteOrderItem(Long id) {
   var OrderItem = getOrderItem(id);
   OrderItem.setDeletedAt(LocalDateTime.now());
   repository.save(OrderItem);
  }
}
