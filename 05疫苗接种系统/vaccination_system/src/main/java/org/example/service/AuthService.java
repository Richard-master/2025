package org.example.service;

import org.example.model.User;

public interface AuthService {
    String register(User user);
    User login(User user);
} 