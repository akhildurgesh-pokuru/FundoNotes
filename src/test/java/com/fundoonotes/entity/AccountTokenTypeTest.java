package com.fundoonotes.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTokenTypeTest {

    @Test
    void values_ShouldContainExpectedTokenTypes() {
        AccountTokenType[] values = AccountTokenType.values();
        assertEquals(2, values.length);
        assertEquals(AccountTokenType.EMAIL_VERIFICATION, AccountTokenType.valueOf("EMAIL_VERIFICATION"));
        assertEquals(AccountTokenType.PASSWORD_RESET, AccountTokenType.valueOf("PASSWORD_RESET"));
    }
}
