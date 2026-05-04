package com.example.demo.shop.product;

import com.example.demo.shop.product.dto.ProductResponseDto;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    Optional<ProductEntity> findByIdAndDeletedAtIsNull(Long id);

    @Query(""" 
    select new com.example.demo.shop.product.dto.ProductResponseDto(
        product.id,
        product.name,
        product.price,
        product.description,
        category.id
        ) from ProductEntity product
        left join product.category category
            where product.deletedAt is null
    """)
  Page<ProductResponseDto> findAllProduct(ProductFilterParams filterParams, Pageable pageable);
}
