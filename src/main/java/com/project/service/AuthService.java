package com.project.service;

import com.project.data.MockDatabase;
import com.project.data.SessionManager;
import com.project.model.User;

public class AuthService {

    public boolean login(String email, String password) {

        for (User user : MockDatabase.users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                SessionManager.setUser(user);
                return true;
            }
        }

        return false;
    }

    public boolean signup(User newUser) {

        // Check if already exists
        for (User user : MockDatabase.users) {
            if (user.getEmail().equals(newUser.getEmail())) {
                return false;
            }
        }

        MockDatabase.users.add(newUser);
        return true;
    }
}