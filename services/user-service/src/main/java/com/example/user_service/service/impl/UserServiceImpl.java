package com.example.user_service.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.user_service.model.entity.User;
import com.example.user_service.model.repository.UserRepository;
import com.example.user_service.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public String getAllUsers(String param) {
        // Implementation here
        return userRepository.findAll().toString();
    }

    @Override
    public User getUserById(Long userId) {
        // Implementation here
        return userRepository.findById(userId).orElse(null);
    }
}
