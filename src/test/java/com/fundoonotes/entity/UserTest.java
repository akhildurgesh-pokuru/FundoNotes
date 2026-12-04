package com.fundoonotes.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void gettersAndSetters_ShouldStoreAndReturnFields() {
        User user = new User();
        assertFalse(user.isEmailVerified());

        user.setId(3L);
        user.setFirstName("Ravi");
        user.setLastName("Kumar");
        user.setEmail("ravi@example.com");
        user.setPassword("hashed");
        user.setEmailVerified(true);

        assertEquals(3L, user.getId());
        assertEquals("Ravi", user.getFirstName());
        assertEquals("Kumar", user.getLastName());
        assertEquals("ravi@example.com", user.getEmail());
        assertEquals("hashed", user.getPassword());
        assertTrue(user.isEmailVerified());
    }
}
