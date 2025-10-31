package com.example.user_service.service;

public interface MailService {
    void sendVerificationEmail(String to,String token);
}
