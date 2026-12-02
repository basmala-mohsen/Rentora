package com.rentora.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.rentora.data.DataStore;
import com.rentora.model.NavRoute;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(new DataStore());
    }

    @Test
    void authenticatesAllActiveRolesAndRoutesCorrectly() {
        AuthService.AuthResult adminRes = authService.login("layla@rentora.com", "admin123", true);
        assertTrue(adminRes.ok());
        assertEquals(NavRoute.USERS, authService.defaultRouteFor(adminRes.user()));
        assertTrue(authService.isStaff());

        AuthService.AuthResult empRes = authService.login("omar@rentora.com", "emp123", false);
        assertTrue(empRes.ok());
        assertEquals(NavRoute.FLEET, authService.defaultRouteFor(empRes.user()));
        assertTrue(authService.isStaff());

        AuthService.AuthResult custRes = authService.login("karim@mail.com", "cust123", false);
        assertTrue(custRes.ok());
        assertEquals(NavRoute.FLEET, authService.defaultRouteFor(custRes.user()));
        assertFalse(authService.isStaff());
    }

    @Test
    void rejectsWrongCredentialsWithDemoMessage() {
        AuthService.AuthResult res = authService.login("layla@rentora.com", "wrong", true);
        assertFalse(res.ok());
        assertEquals("Email or password is incorrect.", res.errorMessage());
        assertFalse(authService.isLoggedIn());
    }

    @Test
    void rejectsSuspendedAccount() {
        AuthService.AuthResult res = authService.login("hany@mail.com", "cust123", true);
        assertFalse(res.ok());
        assertEquals("This account is suspended. Contact an administrator.", res.errorMessage());
    }

    @Test
    void logoutClearsSession() {
        authService.login("layla@rentora.com", "admin123", true);
        assertTrue(authService.isLoggedIn());
        authService.logout();
        assertFalse(authService.isLoggedIn());
        assertNull(authService.getCurrentUser());
    }
}
