package com.example.shop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shop.DTOS.OrderDTO;
import com.example.shop.DTOS.OrderResponseDTO;
import com.example.shop.models.Order;
import com.example.shop.services.OrderServices;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired
    private OrderServices service;

   @PostMapping("/{userId}")
    public ResponseEntity<Order> create(@PathVariable Long userId, @Valid @RequestBody OrderDTO order) {
        return service.createOrder(userId, order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> listByOrderId(@PathVariable Long id) {
        return service.listOrderById(id);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return service.listAllOrders();
    }
    
}
