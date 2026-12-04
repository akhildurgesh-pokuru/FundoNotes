package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validNote_ShouldPassValidation() {
        NoteRequestDto dto = new NoteRequestDto("Title", "Description");
        assertEquals("Title", dto.title());
        assertEquals("Description", dto.description());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void blankOrTooLongFields_ShouldFailValidation() {
        assertFalse(validator.validate(new NoteRequestDto("", "Desc")).isEmpty());
        assertFalse(validator.validate(new NoteRequestDto("a".repeat(201), "Desc")).isEmpty());
        assertFalse(validator.validate(new NoteRequestDto("Title", "a".repeat(10001))).isEmpty());
    }
}
