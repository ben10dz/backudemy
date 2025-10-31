package com.example.user_service.service;

import com.example.user_service.model.entity.User;

public interface RegistrationService {
    // String sendVerificationEmail(String email);
    User registerUser(String email, String password, String fullName);
    void createAndSendVerificationToken(String email);
    boolean verifyToken(String token);
}