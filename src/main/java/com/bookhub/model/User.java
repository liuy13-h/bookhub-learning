package com.bookhub.model;

public class User {
    private final String username;
    private final String displayName;
    private final String password;
    private final boolean active;

    public User(String username, String displayName, String password, boolean active) {
        this.username = username;
        this.displayName = displayName;
        this.password = password;
        this.active = active;
    }

    public String getUsername() { return username; }
    public String getDisplayName() { return displayName; }
    public String getPassword() { return password; }
    public boolean isActive() { return active; }
}