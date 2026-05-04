package com.example.demo.shop.orderItem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemResponseDto {
   private Long id;

   private Long orderId;

   private Long productId;

   private Integer quantity;
}
