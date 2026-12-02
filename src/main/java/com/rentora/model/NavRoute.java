package com.rentora.model;

import com.rentora.ui.theme.Icons;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * Application routes with their sidebar section, icon, and RBAC visibility.
 */
public enum NavRoute {
    USERS(
            NavSection.ADMINISTRATION,
            "Users",
            "Add, update, delete and search employees and customers.",
            Icons.Icon.USERS,
            EnumSet.of(Role.ADMIN)),
    VEHICLES(
            NavSection.ADMINISTRATION,
            "Vehicles",
            "Add, update, delete, list and search the fleet.",
            Icons.Icon.CAR,
            EnumSet.of(Role.ADMIN)),
    TYPES(
            NavSection.ADMINISTRATION,
            "Vehicle types",
            "Manage the categories vehicles are grouped under, such as sedan, SUV and economy.",
            Icons.Icon.TAG,
            EnumSet.of(Role.ADMIN)),
    FLEET(
            NavSection.OPERATIONS,
            "Fleet & availability",
            "Search our vehicles by brand, type and daily price.",
            Icons.Icon.SEARCH,
            EnumSet.of(Role.ADMIN, Role.EMPLOYEE, Role.CUSTOMER)),
    RENTALS(
            NavSection.OPERATIONS,
            "Rentals",
            "Update or cancel a rental. What you can change depends on its status.",
            Icons.Icon.LIST,
            EnumSet.of(Role.ADMIN, Role.EMPLOYEE, Role.CUSTOMER)),
    NEW_RENTAL(
            NavSection.OPERATIONS,
            "New rental",
            "Pick a customer and vehicle. Overlapping dates are blocked and the total is calculated for you.",
            Icons.Icon.PLUS,
            EnumSet.of(Role.ADMIN, Role.EMPLOYEE)),
    VEHICLE_RETURN(
            NavSection.OPERATIONS,
            "Vehicle return",
            "Record the actual return date. The final cost and the vehicle's availability update together.",
            Icons.Icon.RETURN,
            EnumSet.of(Role.ADMIN, Role.EMPLOYEE)),
    REPORTS(
            NavSection.REPORTS,
            "Rental & vehicle reports",
            "Administrators only. Filter rentals by date, customer and vehicle.",
            Icons.Icon.CHART,
            EnumSet.of(Role.ADMIN)),
    REVENUE(
            NavSection.REPORTS,
            "Revenue",
            "Total rental revenue for the selected period. Cancelled rentals are excluded.",
            Icons.Icon.DOLLAR,
            EnumSet.of(Role.ADMIN)),
    PROFILE(
            NavSection.ACCOUNT,
            "My profile",
            "Update your personal information. Your ID is assigned by the system and cannot be changed.",
            Icons.Icon.USER,
            EnumSet.of(Role.ADMIN, Role.EMPLOYEE, Role.CUSTOMER));

    private final NavSection section;
    private final String label;
    private final String subtitle;
    private final Icons.Icon icon;
    private final Set<Role> allowedRoles;

    NavRoute(NavSection section, String label, String subtitle, Icons.Icon icon, EnumSet<Role> allowedRoles) {
        this.section = section;
        this.label = label;
        this.subtitle = subtitle;
        this.icon = icon;
        this.allowedRoles = allowedRoles;
    }

    public NavSection getSection() {
        return section;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Returns the role-contextual navigation label (e.g. "My rentals" for customers).
     */
    public String labelFor(Role role) {
        if (this == RENTALS && role == Role.CUSTOMER) {
            return "My rentals";
        }
        return label;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public Icons.Icon getIcon() {
        return icon;
    }

    public boolean canAccess(Role role) {
        return role != null && allowedRoles.contains(role);
    }

    /**
     * Returns all routes accessible to the given role in sidebar display order.
     */
    public static List<NavRoute> routesFor(Role role) {
        List<NavRoute> result = new ArrayList<>();
        if (role == null) {
            return result;
        }
        for (NavRoute route : values()) {
            if (route.canAccess(role)) {
                result.add(route);
            }
        }
        return result;
    }
}
