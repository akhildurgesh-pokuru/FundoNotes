package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validCredentials_ShouldPassValidation() {
        LoginRequestDto dto = new LoginRequestDto("user@example.com", "Password@123");
        assertEquals("user@example.com", dto.email());
        assertEquals("Password@123", dto.password());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void invalidFields_ShouldFailValidation() {
        assertFalse(validator.validate(new LoginRequestDto("bad", "Password@123")).isEmpty());
        assertFalse(validator.validate(new LoginRequestDto("user@example.com", "")).isEmpty());
    }
}
