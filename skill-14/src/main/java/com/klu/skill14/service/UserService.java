package com.klu.skill14.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.skill14.entity.User;
import com.klu.skill14.repository.UserRepository;
import com.klu.skill14.dto.UserDTO;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(User user) {
        if (repo.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username already exists");
        }
        return repo.save(user);
    }

    public UserDTO login(User user) {
        User u = repo.findByUsername(user.getUsername());

        if (u != null && u.getPassword().equals(user.getPassword())) {
            return new UserDTO(u.getId(), u.getUsername(), u.getEmail());
        }

        throw new RuntimeException("Invalid Username or Password");
    }

    public UserDTO getUser(Long id) {
        User u = repo.findById(id).orElse(null);

        if (u != null) {
            return new UserDTO(u.getId(), u.getUsername(), u.getEmail());
        }

        return null;
    }
}