package com.example.demo.shop.product;

import com.example.demo.shop.category.CategoryService;
import com.example.demo.shop.product.dto.ProductRequestDto;
import com.example.demo.shop.product.dto.ProductResponseDto;
import com.example.demo.shop.product.dto.ProductUpdateRequestDto;
import java.time.LocalDateTime;
import java.util.Locale.Category;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
  private final ProductRepository repository;
  private final ProductMapper mapper;
  private final CategoryService categoryService;

  @Override
  public Page<ProductResponseDto> getAllProduct(ProductFilterParams filterParams,
      Pageable pageable) {
    return repository.findAllProduct(filterParams,pageable);
  }

  @Override
  public ProductEntity getProduct(Long id) {
    return repository.findByIdAndDeletedAtIsNull(id).orElseThrow(()->
        new RuntimeException("Product not found with id{}"+id));
  }

  @Override
  public ProductResponseDto getById(Long id) {
    var product = getProduct(id);
    return mapper.toDto(repository.save(product));
  }

  @Override
  public ProductResponseDto createProduct(ProductRequestDto requestDto) {
    var product = mapper.toEntity(requestDto);

    Optional.ofNullable(requestDto.getCategoryId())
        .map(categoryService::getCategory)
        .ifPresent(product::setCategory);

    return mapper.toDto(repository.save(product));
  }

  @Override
  public ProductResponseDto updateProduct(Long id, ProductUpdateRequestDto updateRequestDto) {
    var product = getProduct(id);
    mapper.partialUpdate(product,updateRequestDto);
    return mapper.toDto(repository.save(product));
  }

  @Override
  public void deleteProduct(Long id) {
  var product = getProduct(id);
  product.setDeletedAt(LocalDateTime.now());
  repository.save(product);
  }
}
