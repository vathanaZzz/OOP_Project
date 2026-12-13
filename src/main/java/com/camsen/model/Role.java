package com.camsen.model;

/** Roles a CAMSEN account can have. */
public enum Role {
    ADMIN("Administrator"),
    USER("Standard User");

    private final String displayName;

    Role(String displayName) { this.displayName = displayName; }

    public String getDisplayName() { return displayName; }
}
