package com.example.shop.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.shop.DTOS.OrderDTO;
import com.example.shop.DTOS.OrderResponseDTO;
import com.example.shop.models.Order;
import com.example.shop.models.User;
import com.example.shop.repositories.OrderRepository;
import com.example.shop.repositories.UserRepository;


@Service
public class OrderServices {
    
    @Autowired
    private OrderRepository repository;

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<Order> createOrder(Long userId,OrderDTO order){
        try{
            
            Optional<User> user = userRepository.findById(userId);
            if(user.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            
            Order newOrder = Order.builder()
                    .name(order.getName())
                    .description(order.getDescription())
                    .user(user.get())
                    .build();

            Order savedOrder = repository.save(newOrder);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
            
           } catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public ResponseEntity<OrderResponseDTO> listOrderById(Long id){
       return repository.findById(id)
            .map(order -> ResponseEntity.ok(OrderResponseDTO.from(order)))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    public ResponseEntity<List<Order>> listAllOrders(){
        List<Order> orders = repository.findAll();
        if(orders.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        return ResponseEntity.ok(orders);
    }

   
}
