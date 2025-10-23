package com.example.shop.DTOS;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public class OrderDTO {

    @NotNull(message = "O nome do pedido é obrigatório")
    @Size(min = 3, max = 50)
    private String name;

    @NotNull(message = "A descrição é obrigatória")
    @Size(min = 3, max = 100)
    private String description;

    private Long user_id;

    // Getters e setters gerados pelo Lombok
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Long getUserId() { return user_id; }
}
