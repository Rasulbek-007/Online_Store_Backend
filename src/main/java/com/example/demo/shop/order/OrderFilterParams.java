package com.example.demo.shop.order;

import com.example.demo.shop.enums.OrderStatus;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class OrderFilterParams {
  private String product;

  private Integer quantity;

  private BigDecimal totalPrice;

  private OrderStatus status;
}
