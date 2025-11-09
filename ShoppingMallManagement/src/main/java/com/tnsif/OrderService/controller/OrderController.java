package com.tnsif.OrderService.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.OrderService.entity.OrderEntity;
import com.tnsif.OrderService.service.OrderService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // Get all orders
    @GetMapping
    public List<OrderEntity> list() {
        return service.listAll();
    }

    // Add a new order
    @PostMapping
    public ResponseEntity<OrderEntity> add(@RequestBody OrderEntity order) {
        try {
            OrderEntity savedOrder = service.save(order);
            return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> get(@PathVariable Integer id) {
        try {
            OrderEntity order = service.get(id);
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete order by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    // Update order details
    @PutMapping("/{id}")
    public ResponseEntity<OrderEntity> update(@PathVariable Integer id, @RequestBody OrderEntity updatedOrder) {
        try {
            OrderEntity exist = service.get(id);
            exist.setCustomerName(updatedOrder.getCustomerName());
            exist.setOrderDate(updatedOrder.getOrderDate());
            exist.setTotalAmount(updatedOrder.getTotalAmount());
            exist.setStatus(updatedOrder.getStatus());
            exist.setPaymentMethod(updatedOrder.getPaymentMethod());

            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

