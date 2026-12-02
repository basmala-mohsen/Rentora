package com.rentora.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.rentora.model.Role;
import com.rentora.model.User;
import com.rentora.model.UserStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DataStoreTest {

    private DataStore store;

    @BeforeEach
    void setUp() {
        store = new DataStore();
    }

    @Test
    void seedsSevenDemoUsersAcrossThreeRoles() {
        assertEquals(7, store.getAllUsers().size());
        assertEquals(1, store.getUsersByRole(Role.ADMIN).size());
        assertEquals(2, store.getUsersByRole(Role.EMPLOYEE).size());
        assertEquals(4, store.getUsersByRole(Role.CUSTOMER).size());
    }

    @Test
    void findsUserByEmailCaseInsensitively() {
        User found = store.findUserByEmail("  LAYLA@RENTORA.COM ").orElseThrow();
        assertEquals("U-1001", found.getId());
        assertEquals("LH", found.getInitials());
    }

    @Test
    void addUpdateDeleteMaintainIndexes() {
        String id = store.nextUserId(Role.CUSTOMER);
        assertEquals("U-2014", id);

        User created = new User(id, "Tariq Nabil", "tariq@mail.com", "+20 111 000 0000", "", Role.CUSTOMER, UserStatus.ACTIVE, "pass123");
        store.addUser(created);
        assertEquals(5, store.getUsersByRole(Role.CUSTOMER).size());
        assertTrue(store.findUserByEmail("tariq@mail.com").isPresent());

        User updated = new User(id, "Tariq Nabil", "tariq.nabil@rentora.com", "+20 111 000 0000", "Cairo", Role.EMPLOYEE, UserStatus.ACTIVE, "pass123");
        store.updateUser(updated);
        assertTrue(store.findUserByEmail("tariq@mail.com").isEmpty());
        assertTrue(store.findUserByEmail("tariq.nabil@rentora.com").isPresent());
        assertEquals(4, store.getUsersByRole(Role.CUSTOMER).size());
        assertEquals(3, store.getUsersByRole(Role.EMPLOYEE).size());

        assertTrue(store.deleteUser(id));
        assertFalse(store.deleteUser(id));
        assertEquals(2, store.getUsersByRole(Role.EMPLOYEE).size());
    }

    @Test
    void rejectsDuplicateEmailOnAdd() {
        User dup = new User("U-9999", "Dup", "layla@rentora.com", "", "", Role.CUSTOMER, UserStatus.ACTIVE, "secret12");
        assertThrows(IllegalArgumentException.class, () -> store.addUser(dup));
    }

    @Test
    void resetRestoresSeededState() {
        store.deleteUser("U-2013");
        assertEquals(6, store.getAllUsers().size());
        store.reset();
        assertEquals(7, store.getAllUsers().size());
        assertTrue(store.findUserById("U-2013").isPresent());
    }
}
