package com.example.user_service.service.impl;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.user_service.model.entity.User;
import com.example.user_service.model.entity.VerificationToken;
import com.example.user_service.model.repository.UserRepository;
import com.example.user_service.model.repository.VerificationTokenRepository;
import com.example.user_service.service.MailService;
import com.example.user_service.service.RegistrationService;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final UserRepository userRepository;
    private final VerificationTokenRepository tokenRepository;

    @Autowired
    private MailService emailService;

    RegistrationServiceImpl(UserRepository userRepository, VerificationTokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
    }

    // @Override
    // public String sendVerificationEmail(String email) {
    // String token = UUID.randomUUID().toString();
    // emailService.sendVerificationEmail(email, token);
    // return token;
    // }

    @Override
    public String registerUser(String email, String password) {
        // Implementation here
        if (userRepository.findByEmail(email) != null) {
            return "User already exists";
        }
        return null;
    }

    @Override
    public void createAndSendVerificationToken(String email) {
        // Implementation here
        String token = UUID.randomUUID().toString();
        VerificationToken vt = new VerificationToken();
        vt.setToken(token);
        vt.setEmail(email);
        vt.setExpiryDate(Instant.now().plusMillis(1800000)); // 30 minutes expiry
        tokenRepository.save(vt);
        try {
            emailService.sendVerificationEmail(email, token);
        } catch (Exception e) {
            // Handle exception (e.g., log it)
            throw new RuntimeException("Failed to send verification email", e);
        }

    }

    @Override
    public boolean verifyToken(String token) {
        // Implementation here
        VerificationToken vt = tokenRepository.findByToken(token).get();
        if (vt != null && vt.getExpiryDate().isAfter(Instant.now())) {
            User user = userRepository.findByEmail(vt.getEmail()).get();
            user.setEnabled(true);
            userRepository.save(user);  
            return true;
        }
        tokenRepository.delete(vt);
        return false;
    }
}
