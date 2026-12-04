package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidAccountTokenExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        InvalidAccountTokenException exception =
                new InvalidAccountTokenException("Invalid or expired token");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("Invalid or expired token", exception.getMessage());
    }
}
