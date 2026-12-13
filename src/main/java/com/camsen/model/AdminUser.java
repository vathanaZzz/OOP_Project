package com.camsen.model;

/** INHERITANCE: an administrator can do everything. */
public class AdminUser extends User {
    public AdminUser(String email, String fullName, String rawPassword) {
        super(email, fullName, rawPassword);
    }

    @Override public Role getRole() { return Role.ADMIN; }
    @Override public boolean canManageUsers() { return true; }
    @Override public boolean canControlDevices() { return true; }
}
