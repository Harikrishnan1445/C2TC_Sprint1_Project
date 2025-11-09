package com.tnsif.OrderService.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.OrderService.entity.OrderEntity;
import com.tnsif.OrderService.repository.OrderRepository;

import jakarta.persistence.NoResultException;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    // Get all orders
    public List<OrderEntity> listAll() {
        return repository.findAll();
    }

    // Save a new order
    public OrderEntity save(OrderEntity order) {
        return repository.save(order);
    }


    // Get order by ID
    public OrderEntity get(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoResultException("Order not found with ID: " + id));
    }

    // Delete order by ID
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoResultException("Order not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    // Update order details
    public void update(OrderEntity order) {
        repository.save(order);
    }

    // Get orders by status (e.g., "Pending", "Delivered")
    public List<OrderEntity> getOrdersByStatus(String status) {
        return repository.findByStatus(status);
    }

    // Search orders by customer name (case-insensitive)
    public List<OrderEntity> searchByCustomerName(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }
}
