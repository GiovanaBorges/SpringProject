package com.example.shop.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shop.models.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{
    Optional<Order> findByName(String name);
    List<Order> findByUserId(Long userId); 
}
