package com.fundoonotes.dto.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EmailRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validEmail_ShouldHaveNoViolations() {
        EmailRequestDto dto = new EmailRequestDto("user@example.com");
        assertEquals("user@example.com", dto.email());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void invalidOrBlankEmail_ShouldFailValidation() {
        Set<ConstraintViolation<EmailRequestDto>> blank = validator.validate(new EmailRequestDto(" "));
        assertFalse(blank.isEmpty());

        Set<ConstraintViolation<EmailRequestDto>> malformed = validator.validate(new EmailRequestDto("not-an-email"));
        assertFalse(malformed.isEmpty());
    }
}
