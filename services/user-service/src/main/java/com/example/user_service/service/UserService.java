package com.example.user_service.service;

import com.example.user_service.model.dto.UserDto;
import com.example.user_service.model.dto.request.LoginRequest;
import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.model.dto.response.AuthResponse;

public interface UserService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserDto getUserByUsername(String username);

    // UserDto getUserById(Integer id);
}
