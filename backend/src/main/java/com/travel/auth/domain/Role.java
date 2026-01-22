package com.travel.auth.domain;

public enum Role {
    USER("ROLE_USER", "Standard user"),
    ADMIN("ROLE_ADMIN", "Administrator");

    private final String authority;
    private final String description;

    Role(String authority, String description) {
        this.authority = authority;
        this.description = description;
    }

    public String getAuthority() {
        return authority;
    }

    public String getDescription() {
        return description;
    }
}
