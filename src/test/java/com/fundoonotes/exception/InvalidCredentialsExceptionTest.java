package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidCredentialsExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        InvalidCredentialsException exception =
                new InvalidCredentialsException("Bad credentials");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("Bad credentials", exception.getMessage());
    }
}
