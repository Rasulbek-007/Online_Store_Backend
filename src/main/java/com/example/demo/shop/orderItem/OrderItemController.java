package com.example.demo.shop.orderItem;

import com.example.demo.shop.orderItem.dto.OrderItemRequestDto;
import com.example.demo.shop.orderItem.dto.OrderItemResponseDto;
import com.example.demo.shop.orderItem.dto.OrderItemUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/OrderItem")
public class OrderItemController {
    private final OrderItemService service;

    @GetMapping
    public ResponseEntity<Page<OrderItemResponseDto>> getAllOrderItem(OrderItemFilterParams filterParams,
        Pageable pageable){
      return ResponseEntity.ok(service.getAllOrderItem(filterParams,pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponseDto> getById(@PathVariable Long id){
      return ResponseEntity.ok(service.getById(id));
    }
    @PostMapping
    public ResponseEntity<OrderItemResponseDto> createOrderItem(@RequestBody OrderItemRequestDto requestDto){
      return ResponseEntity.status(HttpStatus.CREATED).body(service.createOrderItem(requestDto));
    }
    @PatchMapping("/{id}")
  public ResponseEntity<OrderItemResponseDto> updateOrderItem(@PathVariable Long id,@RequestBody
        OrderItemUpdateRequestDto updateRequestDto){
      return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.updateOrderItem(id, updateRequestDto));
    }
    @DeleteMapping("/{id}")
  public ResponseEntity<OrderItemResponseDto> deleteOrderItem(@PathVariable Long id){
      service.deleteOrderItem(id);
      return ResponseEntity.noContent().build();
    }
}
