package com.klu.skill14.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.skill14.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}