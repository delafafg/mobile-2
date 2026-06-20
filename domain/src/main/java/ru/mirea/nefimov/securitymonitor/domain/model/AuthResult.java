package ru.mirea.nefimov.securitymonitor.domain.model;

public class AuthResult {
    private final boolean success;
    private final String message;
    private final UserSession session;

    public AuthResult(boolean success, String message, UserSession session) {
        this.success = success;
        this.message = message;
        this.session = session;
    }

    public static AuthResult success(UserSession session) {
        return new AuthResult(true, "Login successful", session);
    }

    public static AuthResult error(String message) {
        return new AuthResult(false, message, UserSession.guest());
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public UserSession getSession() {
        return session;
    }
}
