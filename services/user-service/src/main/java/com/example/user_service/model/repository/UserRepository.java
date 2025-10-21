package com.example.user_service.model.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.user_service.model.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

     // Optional<User> findById(Long userId);

     Optional<User> findByUsername(String username);

     Optional<User> findByEmail(String email);
}
