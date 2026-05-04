package com.example.demo.shop.category;

import com.example.demo.shop.category.dto.CategoryRequestDto;
import com.example.demo.shop.category.dto.CategoryResponseDto;
import com.example.demo.shop.category.dto.CategoryUpdateRequestDto;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
  private final CategoryRepository repository;
  private final CategoryMapper mapper;

  @Override
  public Page<CategoryResponseDto> getAllCategory(CategoryFilterParams filterParams,
      Pageable pageable) {
    return repository.findAllCategory(filterParams,pageable);
  }

  @Override
  public CategoryEntity getCategory(Long id) {
    return repository.findByIdAndDeletedAtIsNull(id).orElseThrow(()->
        new RuntimeException("Category not found with id{}" +  id));
  }

  @Override
  public CategoryResponseDto getById(Long id) {
    var category = getCategory(id);
    return mapper.toDto(repository.save(category));
  }

  @Override
  public CategoryResponseDto createCategory(CategoryRequestDto requestDto) {
    var category = mapper.toEntity(requestDto);
    return mapper.toDto(repository.save(category));
  }

  @Override
  public CategoryResponseDto updateCategory(Long id, CategoryUpdateRequestDto updateRequestDto) {
    var category = getCategory(id);
    mapper.partialUpdate(category,updateRequestDto);
    return mapper.toDto(repository.save(category));
  }

  @Override
  public void deleteCategory(Long id) {
  var category = getCategory(id);
  category.setDeletedAt(LocalDateTime.now());
  repository.save(category);
  }
}
