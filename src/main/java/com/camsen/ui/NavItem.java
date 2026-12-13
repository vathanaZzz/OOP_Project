package com.camsen.ui;

/** Sidebar entries. Enums can carry data and behaviour too. */
public enum NavItem {
    DASHBOARD("Dashboard", "\u25A6", false),
    USER("User", "\u263A", true),        // admin only
    ACTIVITY("Activity", "\u223F", false),
    SETTING("Setting", "\u2699", false);

    private final String label;
    private final String icon;
    private final boolean adminOnly;

    NavItem(String label, String icon, boolean adminOnly) {
        this.label = label;
        this.icon = icon;
        this.adminOnly = adminOnly;
    }

    public String getLabel() { return label; }
    public String getIcon() { return icon; }
    public boolean isAdminOnly() { return adminOnly; }
}
