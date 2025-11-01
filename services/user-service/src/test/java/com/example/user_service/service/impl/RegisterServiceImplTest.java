package com.example.user_service.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.model.entity.Role;
import com.example.user_service.model.entity.User;
import com.example.user_service.model.repository.RoleRepository;
import com.example.user_service.model.repository.UserRepository;
import com.example.user_service.service.RegisterService;

@WebMvcTest(RegisterServiceImplTest.class)
public class RegisterServiceImplTest {

    @Mock
    private UserRepository userRepository;

     @Mock
    private RoleRepository roleRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private RegisterService registerService;


    @Test
    public void testSendOTPToEmail() {
        String email = "letrongbach02@gmail.com";
        registerService.createAndSendVerificationToken(email);
        verify(userRepository).findByEmail(email);
    }

    @Test
    void register_withExistingRole_savesUser() {
        RegisterRequest req = new RegisterRequest();
        req.setPassword("pass123");
        req.setFullname("John Doe");
        req.setEmail("john@example.com");

        when(roleRepository.findByName("USER")).thenReturn(Optional.of(new Role("USER")));
        when(passwordEncoder.encode("pass123")).thenReturn("encoded");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        User user = registerService.registerUser(req);

        assertEquals("User registered successfully", user);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());
        User saved = userCaptor.getValue();
        assertEquals("john@example.com", saved.getEmail());
        assertEquals("encoded", saved.getPassword());
        assertTrue(saved.getRoles().stream().anyMatch(r -> "USER".equals(r.getName())));
    }

    @Test
    void register_roleMissing_createsAndSavesRole() {
        when(roleRepository.findByName("USER")).thenReturn(Optional.empty());
        Role savedRole = new Role("USER");
        when(roleRepository.save(any(Role.class))).thenReturn(savedRole);
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        RegisterRequest req = new RegisterRequest();
        req.setEmail("john@example.com");
        req.setPassword("pass123");
        req.setFullname("John Doe");

        User userResult = registerService.registerUser(req);

        assertNotNull(userResult);
        assertEquals("john@example.com", userResult.getEmail());
        assertTrue(userResult.getRoles().stream().anyMatch(r -> "USER".equals(r.getName())));
        verify(roleRepository).save(any(Role.class));
        verify(userRepository).save(any(User.class));
    }
}
