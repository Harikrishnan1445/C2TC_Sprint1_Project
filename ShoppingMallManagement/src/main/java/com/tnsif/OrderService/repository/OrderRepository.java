package com.tnsif.OrderService.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.OrderService.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {

    // Find orders by status (e.g., "Pending", "Delivered")
    List<OrderEntity> findByStatus(String status);

    // Find orders by customer name (case-insensitive search)
    List<OrderEntity> findByCustomerNameContainingIgnoreCase(String customerName);
}
