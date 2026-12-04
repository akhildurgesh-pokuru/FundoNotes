package com.fundoonotes.entity;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AccountTokenTest {

    @Test
    void gettersAndSetters_ShouldStoreAndReturnFields() {
        User user = new User();
        user.setId(1L);
        Instant expiresAt = Instant.now().plusSeconds(600);

        AccountToken token = new AccountToken();
        assertNull(token.getId());
        assertFalse(token.isUsed());

        token.setTokenHash("hash123");
        token.setType(AccountTokenType.EMAIL_VERIFICATION);
        token.setUser(user);
        token.setExpiresAt(expiresAt);
        token.setUsed(true);

        assertEquals("hash123", token.getTokenHash());
        assertEquals(AccountTokenType.EMAIL_VERIFICATION, token.getType());
        assertSame(user, token.getUser());
        assertEquals(expiresAt, token.getExpiresAt());
        assertTrue(token.isUsed());
    }
}
