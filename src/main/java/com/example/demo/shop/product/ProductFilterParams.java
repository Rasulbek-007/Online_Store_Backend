package com.example.demo.shop.product;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductFilterParams {
    private String name;

    private BigDecimal price;

    private Long categoryId;
}
