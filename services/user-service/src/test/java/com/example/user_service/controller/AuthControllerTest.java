package com.example.user_service.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import com.example.user_service.model.dto.request.RegisterRequest;
import com.example.user_service.service.RegistrationService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(AuthController.class)

public class AuthControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

     @Test
    void testRegisterUser() throws Exception {
        RegisterRequest dto = new RegisterRequest("user@example.com", "secret123", "John Doe");

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Registered. Check email to verify."));
    }

}
