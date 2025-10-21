package com.example.user_service.service;

import java.util.List;

import com.example.user_service.model.entity.Role;

public interface RoleService {
    
    List<Role> getAllRoles(String param);
}
