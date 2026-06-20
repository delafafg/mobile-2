package ru.mirea.nefimov.securitymonitor.domain.model;

public class UserSession {
    private final String username;
    private final UserRole role;

    public UserSession(String username, UserRole role) {
        this.username = username;
        this.role = role;
    }

    public static UserSession guest() {
        return new UserSession("Guest", UserRole.GUEST);
    }

    public String getUsername() {
        return username;
    }

    public UserRole getRole() {
        return role;
    }

    public boolean isAuthorized() {
        return role == UserRole.ANALYST;
    }
}
