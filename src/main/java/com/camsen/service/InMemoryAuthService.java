package com.camsen.service;

import com.camsen.model.AdminUser;
import com.camsen.model.StandardUser;
import com.camsen.model.User;

import java.util.HashMap;
import java.util.Map;

/** Demo implementation of AuthService with two built-in accounts. */
public class InMemoryAuthService implements AuthService {
    private final Map<String, User> users = new HashMap<>();

    public InMemoryAuthService() {
        register(new AdminUser("admin@camsen.com", "Soun Puthimonouk", "admin123"));
        register(new StandardUser("user@camsen.com", "Demo User", "user123"));
    }

    private void register(User u) { users.put(u.getEmail(), u); }

    @Override
    public User authenticate(String email, String password) throws AuthenticationException {
        if (email == null || email.isBlank() || password == null || password.isEmpty()) {
            throw new AuthenticationException("Please enter your email and password.");
        }
        User user = users.get(email.trim().toLowerCase());
        if (user == null || !user.checkPassword(password)) {
            throw new AuthenticationException("Invalid email or password.");
        }
        return user;
    }
}
