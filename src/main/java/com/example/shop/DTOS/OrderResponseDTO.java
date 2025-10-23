package com.example.shop.DTOS;
import com.example.shop.models.Order;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;

@Builder
public record OrderResponseDTO(Long id, 
    String name, 
    String description,  
    @JsonProperty("user_id") Long userId) {
    public static OrderResponseDTO from(Order order) {
        return new OrderResponseDTO(
            order.getId(),
            order.getName(),
            order.getDescription(),
            order.getUser() != null ? order.getUser().getId() : null
        );
    }
}
