package com.rentora.data;

import com.rentora.model.Role;
import com.rentora.model.User;
import com.rentora.model.UserStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * In-memory collection-backed user store and indexes for authentication and demo accounts.
 */
public class DataStore {
    private final Map<String, User> usersById = new LinkedHashMap<>();
    private final Map<String, String> userIdByEmail = new HashMap<>();
    private final Map<Role, Set<String>> userIdsByRole = new EnumMap<>(Role.class);

    public DataStore() {
        for (Role role : Role.values()) {
            userIdsByRole.put(role, new LinkedHashSet<>());
        }
        seed();
    }

    /**
     * Restores the initial demo users.
     */
    public final void reset() {
        usersById.clear();
        userIdByEmail.clear();
        for (Set<String> ids : userIdsByRole.values()) {
            ids.clear();
        }
        seed();
    }

    private void seed() {
        addUser(new User("U-1001", "Layla Hassan", "layla@rentora.com", "+20 100 555 0101", "12 Nile Corniche, Cairo", Role.ADMIN, UserStatus.ACTIVE, "admin123"));
        addUser(new User("U-1042", "Omar Farouk", "omar@rentora.com", "+20 100 555 0142", "", Role.EMPLOYEE, UserStatus.ACTIVE, "emp123"));
        addUser(new User("U-1043", "Nour Salem", "nour@rentora.com", "+20 100 555 0143", "", Role.EMPLOYEE, UserStatus.ACTIVE, "emp123"));
        addUser(new User("U-2010", "Karim Adel", "karim@mail.com", "+20 111 555 0210", "", Role.CUSTOMER, UserStatus.ACTIVE, "cust123"));
        addUser(new User("U-2011", "Mariam Youssef", "mariam@mail.com", "+20 111 555 0211", "", Role.CUSTOMER, UserStatus.ACTIVE, "cust123"));
        addUser(new User("U-2012", "Hany Mostafa", "hany@mail.com", "+20 111 555 0212", "", Role.CUSTOMER, UserStatus.SUSPENDED, "cust123"));
        addUser(new User("U-2013", "Salma Ibrahim", "salma@mail.com", "+20 111 555 0213", "", Role.CUSTOMER, UserStatus.ACTIVE, "cust123"));
    }

    public Optional<User> findUserById(String id) {
        return id == null ? Optional.empty() : Optional.ofNullable(usersById.get(id));
    }

    public Optional<User> findUserByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        String id = userIdByEmail.get(normalize(email));
        return id == null ? Optional.empty() : Optional.ofNullable(usersById.get(id));
    }

    public List<User> getAllUsers() {
        return Collections.unmodifiableList(new ArrayList<>(usersById.values()));
    }

    public List<User> getUsersByRole(Role role) {
        if (role == null) {
            return getAllUsers();
        }
        Set<String> ids = userIdsByRole.get(role);
        List<User> list = new ArrayList<>(ids.size());
        for (String id : ids) {
            User user = usersById.get(id);
            if (user != null) {
                list.add(user);
            }
        }
        return Collections.unmodifiableList(list);
    }

    public void addUser(User user) {
        if (usersById.containsKey(user.getId())) {
            throw new IllegalArgumentException("Duplicate user ID: " + user.getId());
        }
        String emailKey = normalize(user.getEmail());
        if (userIdByEmail.containsKey(emailKey)) {
            throw new IllegalArgumentException("Another user already has this email: " + user.getEmail());
        }
        usersById.put(user.getId(), user);
        userIdByEmail.put(emailKey, user.getId());
        userIdsByRole.get(user.getRole()).add(user.getId());
    }

    public void updateUser(User updated) {
        User existing = usersById.get(updated.getId());
        if (existing == null) {
            throw new IllegalArgumentException("User not found: " + updated.getId());
        }
        String oldEmailKey = normalize(existing.getEmail());
        String newEmailKey = normalize(updated.getEmail());
        String ownerOfNewEmail = userIdByEmail.get(newEmailKey);
        if (ownerOfNewEmail != null && !ownerOfNewEmail.equals(updated.getId())) {
            throw new IllegalArgumentException("Another user already has this email: " + updated.getEmail());
        }

        if (!oldEmailKey.equals(newEmailKey)) {
            userIdByEmail.remove(oldEmailKey);
            userIdByEmail.put(newEmailKey, updated.getId());
        }
        if (existing.getRole() != updated.getRole()) {
            userIdsByRole.get(existing.getRole()).remove(updated.getId());
            userIdsByRole.get(updated.getRole()).add(updated.getId());
        }
        usersById.put(updated.getId(), updated);
    }

    public boolean deleteUser(String id) {
        User removed = usersById.remove(id);
        if (removed == null) {
            return false;
        }
        userIdByEmail.remove(normalize(removed.getEmail()));
        userIdsByRole.get(removed.getRole()).remove(id);
        return true;
    }

    public String nextUserId(Role role) {
        int floor = role == Role.CUSTOMER ? 2013 : 1043;
        return nextDashId("U", usersById.keySet(), floor);
    }

    private static String nextDashId(String prefix, Set<String> existingIds, int floor) {
        int max = floor;
        for (String id : existingIds) {
            String[] parts = id.split("-");
            if (parts.length == 2) {
                try {
                    max = Math.max(max, Integer.parseInt(parts[1]));
                } catch (NumberFormatException ignored) {
                    // Ignore non-numeric suffixes.
                }
            }
        }
        return String.format("%s-%04d", prefix, max + 1);
    }

    private static String normalize(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }
}
