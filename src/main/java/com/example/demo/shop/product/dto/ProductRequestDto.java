package com.example.demo.shop.product.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductRequestDto {
   private String name;

   private BigDecimal price;

   private String description;

   private Long categoryId;
}
