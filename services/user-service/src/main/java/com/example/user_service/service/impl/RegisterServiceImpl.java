package com.example.user_service.service.impl;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.model.entity.Role;
import com.example.user_service.model.entity.User;
import com.example.user_service.model.entity.VerificationToken;
import com.example.user_service.model.repository.RoleRepository;
import com.example.user_service.model.repository.UserRepository;
import com.example.user_service.model.repository.VerificationTokenRepository;
import com.example.user_service.service.MailService;
import com.example.user_service.service.RegisterService;

@Service
public class RegisterServiceImpl implements RegisterService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final VerificationTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService emailService;

    RegisterServiceImpl(UserRepository userRepository, VerificationTokenRepository tokenRepository,
            RoleRepository roleRepository, PasswordEncoder passwordEncoder, MailService emailService) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Override
    public User registerUser(RegisterRequest registerRequest) {

        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email is already in use");
        }

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setFullname(registerRequest.getFullname());
        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> {
                    Role newRole = new Role("USER");
                    return roleRepository.save(newRole);
                });
        user.addRole(userRole);
        return userRepository.save(user);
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
        return false;
    }
}
