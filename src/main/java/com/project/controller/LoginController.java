package com.project.controller;

import com.project.service.AuthService;

public class LoginController {

    private AuthService authService = new AuthService();

    public boolean login(String email, String password) {
        return authService.login(email, password);
    }
}