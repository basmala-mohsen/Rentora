package com.rentora.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavRouteTest {

    @Test
    void adminHasAccessToAllTenRoutes() {
        List<NavRoute> routes = NavRoute.routesFor(Role.ADMIN);
        assertEquals(10, routes.size());
        assertTrue(routes.contains(NavRoute.USERS));
        assertTrue(routes.contains(NavRoute.REPORTS));
        assertTrue(routes.contains(NavRoute.REVENUE));
    }

    @Test
    void employeeHasAccessToFiveOperationalAndProfileRoutes() {
        List<NavRoute> routes = NavRoute.routesFor(Role.EMPLOYEE);
        assertEquals(List.of(
                NavRoute.FLEET,
                NavRoute.RENTALS,
                NavRoute.NEW_RENTAL,
                NavRoute.VEHICLE_RETURN,
                NavRoute.PROFILE), routes);
        assertFalse(NavRoute.USERS.canAccess(Role.EMPLOYEE));
        assertFalse(NavRoute.REVENUE.canAccess(Role.EMPLOYEE));
    }

    @Test
    void customerSeesThreeRoutesWithMyRentalsLabel() {
        List<NavRoute> routes = NavRoute.routesFor(Role.CUSTOMER);
        assertEquals(List.of(NavRoute.FLEET, NavRoute.RENTALS, NavRoute.PROFILE), routes);
        assertEquals("My rentals", NavRoute.RENTALS.labelFor(Role.CUSTOMER));
        assertEquals("Rentals", NavRoute.RENTALS.labelFor(Role.EMPLOYEE));
    }
}
