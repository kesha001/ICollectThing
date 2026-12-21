package org.icollectthing.model.entity;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class UserTest {

    private User userWithAllInfo;

    @BeforeEach
    public void setUp() {
        String username = "testUsername";
        String email = "testEmail";
        String password = "testPass";

        this.userWithAllInfo = new User(
                username, email, password,
                false,
                true,
                false,
                false
        );
    }

    @Test
    @Tag("fast")
    public void testInitializationWithCorrectConstructor() {
        String username = "testUsername";
        String email = "testEmail";
        String password = "testPass";
        User userWithUsernameMailPassword = new User(username, email, password);

        assertEquals(
                email,
                userWithUsernameMailPassword.getEmail(),
                "Email is correct after initializing User"
        );

        assertEquals(
                username,
                userWithUsernameMailPassword.getUsername(),
                "Username is correct after initializing User"
        );

        assertEquals(
                password,
                userWithUsernameMailPassword.getPassword(),
                "Password is correct after initializing User"
        );

        assertArrayEquals(
                new boolean[]{true, true, true, true},
                new boolean[]{userWithUsernameMailPassword.isAccountNonExpired(),
                        userWithUsernameMailPassword.isAccountNonLocked(),
                        userWithUsernameMailPassword.isCredentialsNonExpired(),
                        userWithUsernameMailPassword.isEnabled()},
                "All default values are initialized correctly"
        );

        User userWithAllInfo = new User(
                username, email, password,
                false,
                true,
                false,
                false
        );

        assertArrayEquals(
                new boolean[]{false, true, false, false},
                new boolean[]{userWithAllInfo.isAccountNonExpired(),
                        userWithAllInfo.isAccountNonLocked(),
                        userWithAllInfo.isCredentialsNonExpired(),
                        userWithAllInfo.isEnabled()},
                "All boolean values are initialized correctly"
        );

        assertNull(userWithAllInfo.getId(), "The id initialized as null");
        assertEquals(
                new HashSet<>(),
                userWithAllInfo.getRoles(),
                "Roles initialized as empty hashset"
                );
        assertEquals(
                new HashSet<>(),
                userWithAllInfo.getRoleNames(),
                "RoleNames initialized as empty hashset"
        );
    }

    @Test
    public void testSettingFields() {

        assertFalse(this.userWithAllInfo.isEnabled());
        this.userWithAllInfo.setEnabled(true);
        assertTrue(this.userWithAllInfo.isEnabled(), "Is enabled status changed");

        assertEquals(0,userWithAllInfo.getRoles().size());
        String role1 = "ADMIN";

        userWithAllInfo.setRoles(new HashSet<String>(List.of(role1)));
        assertEquals(1,userWithAllInfo.getRoles().size());
    }
}
