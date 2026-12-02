package com.rentora.model;

/**
 * Account activation state for Rentora users.
 */
public enum UserStatus {
    ACTIVE("Active"),
    SUSPENDED("Suspended");

    private final String displayName;

    UserStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
