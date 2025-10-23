package com.example.shop.DTOS;

import com.example.shop.ENUM.RolesEnum;

public record UserDTO(String email, String password, String name, RolesEnum roles) {
}