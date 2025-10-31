package com.example.user_service.service;

import com.example.user_service.model.dto.UserDto;
import com.example.user_service.model.dto.request.LoginRequest;
import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.model.dto.response.AuthResponse;

public interface AuthService {

    String sendVerificationEmail(String email);
    
    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserDto getUserByEmail(String email);

    // UserDto getUserById(Integer id);
}
