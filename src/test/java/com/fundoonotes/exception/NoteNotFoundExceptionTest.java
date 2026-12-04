package com.fundoonotes.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteNotFoundExceptionTest {

    @Test
    void constructor_ShouldPreserveMessage() {
        NoteNotFoundException exception =
                new NoteNotFoundException("Note not found");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("Note not found", exception.getMessage());
    }
}
