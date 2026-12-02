package com.rentora.service;

import com.rentora.data.DataStore;
import com.rentora.model.NavRoute;
import com.rentora.model.Role;
import com.rentora.model.User;
import com.rentora.model.UserStatus;
import java.util.Objects;
import java.util.Optional;

/**
 * Handles authentication and role-based session state.
 */
public class AuthService {

    /**
     * Result returned by login attempts.
     */
    public static class AuthResult {
        private final boolean ok;
        private final User user;
        private final String errorMessage;

        private AuthResult(boolean ok, User user, String errorMessage) {
            this.ok = ok;
            this.user = user;
            this.errorMessage = errorMessage;
        }

        public static AuthResult success(User user) {
            return new AuthResult(true, user, null);
        }

        public static AuthResult failure(String message) {
            return new AuthResult(false, null, message);
        }

        public boolean ok() {
            return ok;
        }

        public User user() {
            return user;
        }

        public String errorMessage() {
            return errorMessage;
        }
    }

    private final DataStore dataStore;
    private User currentUser;
    private boolean keepSignedIn;

    public AuthService(DataStore dataStore) {
        this.dataStore = Objects.requireNonNull(dataStore, "dataStore must not be null");
    }

    public AuthResult login(String email, String password, boolean keepSignedIn) {
        if (email == null || email.trim().isEmpty() || password == null) {
            return AuthResult.failure("Email or password is incorrect.");
        }

        Optional<User> match = dataStore.findUserByEmail(email);
        if (match.isEmpty() || !match.get().getPassword().equals(password)) {
            return AuthResult.failure("Email or password is incorrect.");
        }

        User user = match.get();
        if (user.getStatus() != UserStatus.ACTIVE) {
            return AuthResult.failure("This account is suspended. Contact an administrator.");
        }

        this.currentUser = user;
        this.keepSignedIn = keepSignedIn;
        return AuthResult.success(user);
    }

    public void logout() {
        this.currentUser = null;
        this.keepSignedIn = false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isKeepSignedIn() {
        return keepSignedIn;
    }

    public boolean isStaff() {
        return currentUser != null
                && (currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.EMPLOYEE);
    }

    public NavRoute defaultRouteFor(User user) {
        if (user != null && user.getRole() == Role.ADMIN) {
            return NavRoute.USERS;
        }
        return NavRoute.FLEET;
    }
}
