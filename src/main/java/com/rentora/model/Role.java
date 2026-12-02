package com.rentora.model;

/**
 * User roles governing navigation and feature access across Rentora.
 */
public enum Role {
    ADMIN("Administrator"),
    EMPLOYEE("Employee"),
    CUSTOMER("Customer");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
