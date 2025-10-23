package com.example.shop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shop.DTOS.UserDTO;
import com.example.shop.models.User;
import com.example.shop.services.UserServices;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("user")
public class UserController {
    
    @Autowired
    private UserServices services;

    @PostMapping("/addUser")
    public ResponseEntity<User> createUser(@RequestBody UserDTO user) {
        ResponseEntity<User> response = services.saveUser(user);
        return response;
    }
     @GetMapping("/list")
    public ResponseEntity<List<User>> getAllUsers(){
        return services.getAllUsers();
    }
}
