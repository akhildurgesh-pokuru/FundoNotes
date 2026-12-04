package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidNoteStateExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        InvalidNoteStateException exception =
                new InvalidNoteStateException("Note is trashed");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("Note is trashed", exception.getMessage());
    }
}
