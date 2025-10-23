package com.example.shop.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.example.shop.DTOS.OrderDTO;
import com.example.shop.DTOS.OrderResponseDTO;
import com.example.shop.models.Order;
import com.example.shop.models.User;
import com.example.shop.repositories.OrderRepository;
import com.example.shop.repositories.UserRepository;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderServices service;

    @Test
    void shouldCreateOrder(){
        User user = new User();
        user.setId(1L);

        OrderDTO order = OrderDTO.builder()
            .name("teste")
            .description("description")
            .user_id(1L)
            .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArgument(0));

        ResponseEntity<Order> response = service.createOrder(order.getUserId(),order);
        assertEquals(201, response.getStatusCode().value());
        assertEquals("teste", response.getBody().getName());
        
    }

    @Test
    void shouldFindAllOrders(){
        User user = new User();
        user.setId(1L);

        User user2 = new User();
        user2.setId(2L);

        List<Order> orders = List.of(
            new Order(1L,"name","description",user),
            new Order(2L,"product2","description",user2)
        );

        when(orderRepository.findAll()).thenReturn(orders);
        ResponseEntity<List<Order>> result = service.listAllOrders();
        
        assertEquals(2,result.getBody().size());
        assertEquals("description", result.getBody().get(0).getDescription());
        verify(orderRepository,times(1)).findAll();
    }

    @Test
    void shouldFindOrderById(){
        User user = new User();
        user.setId(1L);
        Order order = new Order(1L,"name","description",user);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        ResponseEntity<OrderResponseDTO> result = service.listOrderById(1L);

        assertEquals(200, result.getStatusCode().value());
        verify(orderRepository,times(1)).findById(1L);
    }

    @Test
    void shouldNotFindById(){
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());
        ResponseEntity<OrderResponseDTO> result = service.listOrderById(99L);
        assertEquals(404, result.getStatusCode().value());
        assertNull(result.getBody());
        verify(orderRepository,times(1)).findById(99L);
    }

    @Test
    void shouldNotFindAllOrders() throws Exception{
        when(orderRepository.findAll()).thenReturn(Collections.emptyList());

        ResponseEntity<List<Order>> response = service.listAllOrders();
        assertEquals(404, response.getStatusCode().value());
        verify(orderRepository,times(1)).findAll();
    }
}
