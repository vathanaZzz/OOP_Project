package com.camsen.model;

/** INHERITANCE: a standard user can view and control devices, but not manage users. */
public class StandardUser extends User {
    public StandardUser(String email, String fullName, String rawPassword) {
        super(email, fullName, rawPassword);
    }

    @Override public Role getRole() { return Role.USER; }
    @Override public boolean canManageUsers() { return false; }
    @Override public boolean canControlDevices() { return true; }
}
