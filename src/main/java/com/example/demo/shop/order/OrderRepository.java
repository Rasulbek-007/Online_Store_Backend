package com.example.demo.shop.order;
import com.example.demo.shop.order.dto.OrderResponseDto;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<OrderEntity,Long> {
    Optional<OrderEntity> findByIdAndDeletedAtIsNull(Long id);

    @Query("""
   select new com.example.demo.shop.order.dto.OrderResponseDto(
      order.id,
      order.product,
      order.quantity,
      order.totalPrice,
      order.status
      )from OrderEntity order
   """)
  Page<OrderResponseDto> findAllOrder(OrderFilterParams filterParams, Pageable pageable);
}
