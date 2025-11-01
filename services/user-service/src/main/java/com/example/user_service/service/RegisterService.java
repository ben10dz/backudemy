package com.example.user_service.service;

import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.model.entity.User;

public interface RegisterService {
    User registerUser(RegisterRequest registerRequest);
    void createAndSendVerificationToken(String email);
    boolean verifyToken(String token);
}