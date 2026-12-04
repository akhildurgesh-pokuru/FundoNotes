package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserAlreadyExistsExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        UserAlreadyExistsException exception =
                new UserAlreadyExistsException("User exists");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("User exists", exception.getMessage());
    }
}
