package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserNotFoundExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        UserNotFoundException exception =
                new UserNotFoundException("User not found");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("User not found", exception.getMessage());
    }
}
