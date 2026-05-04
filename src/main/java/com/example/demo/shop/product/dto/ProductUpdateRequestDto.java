package com.example.demo.shop.product.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductUpdateRequestDto {
  private String name;

  private BigDecimal price;

  private String description;
}
