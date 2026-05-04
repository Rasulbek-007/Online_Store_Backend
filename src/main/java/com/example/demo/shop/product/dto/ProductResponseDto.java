package com.example.demo.shop.product.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {
   private Long id;

   private String name;

   private BigDecimal price;

   private String description;

   private Long categoryId;
}
