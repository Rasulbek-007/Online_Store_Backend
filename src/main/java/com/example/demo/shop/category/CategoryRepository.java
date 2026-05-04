package com.example.demo.shop.category;

import com.example.demo.shop.category.dto.CategoryResponseDto;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {
     Optional<CategoryEntity> findByIdAndDeletedAtIsNull(Long id);

     @Query("""
      select new com.example.demo.shop.category.dto.CategoryResponseDto(
      category.id,
      category.name
            ) from CategoryEntity category
        """)
  Page<CategoryResponseDto> findAllCategory(CategoryFilterParams filterParams, Pageable pageable);
}
