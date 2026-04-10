package com.klu.skill14.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.skill14.entity.User;
import com.klu.skill14.service.UserService;
import com.klu.skill14.dto.UserDTO;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public UserDTO login(@RequestBody User user) {
        return service.login(user);
    }

    @GetMapping("/user/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        return service.getUser(id);
    }
}