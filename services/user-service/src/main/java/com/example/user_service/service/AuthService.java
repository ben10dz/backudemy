package com.example.user_service.service;

import com.example.user_service.model.dto.UserDto;
import com.example.user_service.model.dto.request.LoginRequest;
import com.example.user_service.model.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    UserDto getUserByEmail(String email);
}
