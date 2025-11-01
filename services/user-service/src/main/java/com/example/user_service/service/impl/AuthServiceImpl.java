package com.example.user_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.example.user_service.model.dto.UserDto;
import com.example.user_service.model.dto.request.LoginRequest;
import com.example.user_service.model.dto.response.AuthResponse;
import com.example.user_service.model.entity.User;
import com.example.user_service.model.repository.UserRepository;
import com.example.user_service.security.jwt.JwtUtil;
import com.example.user_service.security.service.CustomUserDetails;
import com.example.user_service.service.AuthService;


@Service
public class AuthServiceImpl implements AuthService {

        @Autowired
        private UserRepository userRepository;

        @Autowired
        AuthenticationManager authenticationManager;

        @Autowired
        private JwtUtil jwtTokenProvider;

        @Override
        public AuthResponse login(LoginRequest loginRequest) {
                Authentication authentication = authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                loginRequest.getEmail(),
                                                loginRequest.getPassword()));
                System.out.println("Generated Token:" + authentication);
                SecurityContextHolder.getContext().setAuthentication(authentication);
                CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
                List<String> roles = userDetails.getAuthorities().stream()
                                .map(GrantedAuthority::getAuthority)
                                .collect(Collectors.toList());
                System.out.println("roles: " + roles);

                String accessToken = jwtTokenProvider.generateJwtAccessToken(
                                userDetails.getEmail(),
                                userDetails.getId(),
                                roles);
                String refreshToken = jwtTokenProvider.generateJwtRefreshToken(
                                userDetails.getEmail(),
                                userDetails.getId(),
                                roles);

                AuthResponse loginResponseDto = new AuthResponse(
                                accessToken, refreshToken);
                return loginResponseDto;
        }

        @Override
        public UserDto getUserByEmail(String email) {
                User user = userRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("User not found"));
                return new UserDto(
                                user.getId(),
                                user.getEmail(),
                                user.getEmail());
        }
}
