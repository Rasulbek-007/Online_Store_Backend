package com.example.demo.shop.orderItem;

import com.example.demo.shop.orderItem.dto.OrderItemResponseDto;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemEntity,Long> {
   Optional<OrderItemEntity> findByIdAndDeletedAtIsNull(Long id);


   @Query("""
      select new com.example.demo.shop.orderItem.dto.OrderItemResponseDto(
      orderItem.id,
      order.id,
      product.id,
      orderItem.quantity
      ) from OrderItemEntity orderItem
      left join orderItem.order order
      left join ProductEntity product
""")
  Page<OrderItemResponseDto> findAllOrderItem(OrderItemFilterParams filterParams, Pageable pageable);
}