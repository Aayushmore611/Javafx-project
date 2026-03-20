package com.project.controller;

import com.project.service.AuthService;
import com.project.model.User;

public class SignupController {

    private AuthService authService = new AuthService();

    public boolean signup(String name, String email, String password) {
        User user = new User(name, email, password);
        return authService.signup(user);
    }
}