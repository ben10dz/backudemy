package com.example.user_service.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.user_service.model.entity.Role;
import com.example.user_service.model.repository.RoleRepository;
import com.example.user_service.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;
    @Override
    public List<Role> getAllRoles(String param) {
        // Implementation goes here
        return roleRepository.findAll();
    }
}
