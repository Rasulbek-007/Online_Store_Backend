package com.example.demo.shop.orderItem.dto;

import lombok.Data;

@Data
public class OrderItemRequestDto {
  private Long orderId;

  private Long productId;

   private Integer quantity;
}
