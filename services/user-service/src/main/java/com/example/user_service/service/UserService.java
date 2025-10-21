package com.example.user_service.service;

import com.example.user_service.model.entity.User;

public interface UserService {

    String getAllUsers(String param);
    User getUserById(Long userId);
    // String createUser(String userInfo);
    // String updateUser(String userId, String userInfo);
    // String deleteUser(String userId);
    // String getUserRole(String userId);
}
