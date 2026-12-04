package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LabelRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validName_ShouldPassValidation() {
        LabelRequestDto dto = new LabelRequestDto("Work");
        assertEquals("Work", dto.name());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void blankOrTooLongName_ShouldFailValidation() {
        assertFalse(validator.validate(new LabelRequestDto(" ")).isEmpty());
        assertFalse(validator.validate(new LabelRequestDto("a".repeat(101))).isEmpty());
    }
}
