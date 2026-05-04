package com.example.demo.shop.order;

import com.example.demo.shop.order.dto.OrderRequestDto;
import com.example.demo.shop.order.dto.OrderResponseDto;
import com.example.demo.shop.order.dto.OrderUpdateRequestDto;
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
@RequestMapping("/order")
public class OrderController {
    private final OrderService service;

    @GetMapping
  public ResponseEntity<Page<OrderResponseDto>> getAllOrder(OrderFilterParams filterParams,
        Pageable pageable){
      return ResponseEntity.ok(service.getAllOrder(filterParams,pageable));
    }
    @GetMapping("/{id}")
  public ResponseEntity<OrderEntity> getById(@PathVariable Long id){
      return ResponseEntity.ok(service.getOrder(id));
    }
    @PostMapping
  public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderRequestDto requestDto){
      return ResponseEntity.status(HttpStatus.CREATED).body(service.createOrder(requestDto));
    }
    @PatchMapping("/{id}")
  public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable Long id,@RequestBody
        OrderUpdateRequestDto updateRequestDto){
      return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.updateOrder(id, updateRequestDto));
    }
    @DeleteMapping("/{id}")
  public ResponseEntity<OrderResponseDto> deleteOrder(@PathVariable Long id){
      service.deleteOrder(id);
      return ResponseEntity.noContent().build();
    }
}
