package com.example.demo.shop.product;

import com.example.demo.shop.product.dto.ProductRequestDto;
import com.example.demo.shop.product.dto.ProductResponseDto;
import com.example.demo.shop.product.dto.ProductUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
   Page<ProductResponseDto> getAllProduct(ProductFilterParams filterParams, Pageable pageable);

   ProductEntity getProduct(Long id);

   ProductResponseDto getById(Long id);

   ProductResponseDto createProduct(ProductRequestDto requestDto);

   ProductResponseDto updateProduct(Long id, ProductUpdateRequestDto updateRequestDto);

   void deleteProduct(Long id);
}
