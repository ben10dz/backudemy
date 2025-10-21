package com.example.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.user_service.service.RoleService;

@RestController
public class RoleController {
    @Autowired
    private RoleService roleService;

    public ResponseEntity<?> getAllRoles(String param) {
        return ResponseEntity.ok(roleService.getAllRoles(param));
    }
}
