package com.example.demo.shop.order.dto;

import com.example.demo.shop.enums.OrderStatus;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
   private Long id;

   private String product;

   private Integer quantity;

   private BigDecimal totalPrice;

   private OrderStatus status;
}
