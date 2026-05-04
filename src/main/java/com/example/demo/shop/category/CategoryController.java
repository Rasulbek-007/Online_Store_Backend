package com.example.demo.shop.category;

import com.example.demo.shop.category.dto.CategoryRequestDto;
import com.example.demo.shop.category.dto.CategoryResponseDto;
import com.example.demo.shop.category.dto.CategoryUpdateRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Category")
public class CategoryController {
  private final CategoryService service;

  @GetMapping
  public ResponseEntity<Page<CategoryResponseDto>> getAllCategory(CategoryFilterParams filterParams,
      Pageable pageable){
    return ResponseEntity.ok(service.getAllCategory(filterParams,pageable));
  }
  @GetMapping("/{id}")
  public ResponseEntity<CategoryResponseDto> getById(@PathVariable Long id){
    return ResponseEntity.ok(service.getById(id));
  }
  @PostMapping
  public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto requestDto){
    return ResponseEntity.status(HttpStatus.CREATED).body(service.createCategory(requestDto));
  }
  @PatchMapping("/{id}")
  public ResponseEntity<CategoryResponseDto> updateCategory(@PathVariable Long id,@RequestBody
      CategoryUpdateRequestDto updateRequestDto){
    return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.updateCategory(id, updateRequestDto));
  }
  @DeleteMapping("/{id}")
  public ResponseEntity<CategoryResponseDto> deleteCategory(@PathVariable Long id){
    service.deleteCategory(id);
    return ResponseEntity.noContent().build();
  }
}
