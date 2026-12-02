package com.rentora.model;

/**
 * Ordered navigation sidebar sections.
 */
public enum NavSection {
    ADMINISTRATION("Administration"),
    OPERATIONS("Operations"),
    REPORTS("Reports"),
    ACCOUNT("Account");

    private final String title;

    NavSection(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
