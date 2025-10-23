package com.example.shop.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.shop.DTOS.UserDTO;
import com.example.shop.models.User;
import com.example.shop.repositories.UserRepository;

@Service
public class UserServices {
    
    @Autowired
    private UserRepository repository;

    public ResponseEntity saveUser(UserDTO user){
        try{
            User newUser = User.builder()
                .name(user.name())
                .email(user.email())
                .password(user.password())
                .role(user.roles())
                .build();
            
            User userResult = repository.save(newUser);
            return ResponseEntity.status(201).body(userResult);

        }catch(Exception e){
            return ResponseEntity.status(500).body(e);
        }
    }

    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users = repository.findAll();
        if(users.isEmpty()){
            return ResponseEntity.status(404).body(null);
        } 
        return ResponseEntity.ok(users);
    }

    public User findbyId(Long id) throws Exception{
        return repository.findById(id).orElseThrow(() -> new Exception("User not found"));
    }
}
