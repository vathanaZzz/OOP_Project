package com.camsen.model;

import com.camsen.util.PasswordHasher;

/**
 * ABSTRACTION + ENCAPSULATION:
 * Base class for every account. Fields are private, the password is only
 * stored as a hash, and subclasses must define their own permissions.
 */
public abstract class User {
    private final String email;
    private final String fullName;
    private final String passwordHash;

    protected User(String email, String fullName, String rawPassword) {
        this.email = email.trim().toLowerCase();
        this.fullName = fullName;
        this.passwordHash = PasswordHasher.hash(rawPassword);
    }

    public String getEmail() { return email; }
    public String getFullName() { return fullName; }

    public boolean checkPassword(String rawPassword) {
        return passwordHash.equals(PasswordHasher.hash(rawPassword));
    }

    // Each subclass decides its own behaviour (POLYMORPHISM)
    public abstract Role getRole();
    public abstract boolean canManageUsers();
    public abstract boolean canControlDevices();

    @Override
    public String toString() { return fullName + " <" + email + "> [" + getRole() + "]"; }
}
