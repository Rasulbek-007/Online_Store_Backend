package com.example.demo.shop.category.dto;

import com.example.demo.shop.product.ProductEntity;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDto {

  private Long id;

  private String name;

  private List<ProductEntity> productEntities;

  public CategoryResponseDto(
      Long id,
      String name
  ) {
    this.id = id;
    this.name = name;
  }
}
