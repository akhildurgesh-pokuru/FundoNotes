package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateUserProfileRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validProfileUpdate_ShouldPassValidation() {
        UpdateUserProfileRequestDto dto = new UpdateUserProfileRequestDto("Ravi", "Kumar");
        assertEquals("Ravi", dto.firstName());
        assertEquals("Kumar", dto.lastName());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void blankOrTooLongNames_ShouldFailValidation() {
        assertFalse(validator.validate(new UpdateUserProfileRequestDto("", "Kumar")).isEmpty());
        assertFalse(validator.validate(new UpdateUserProfileRequestDto("Ravi", "a".repeat(101))).isEmpty());
    }
}
