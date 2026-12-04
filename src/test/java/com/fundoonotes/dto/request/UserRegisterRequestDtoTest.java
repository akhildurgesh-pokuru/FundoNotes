package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRegisterRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validRegistration_ShouldPassValidation() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto(
                "Ravi",
                "Kumar",
                "ravi@example.com",
                "Password@123"
        );

        assertEquals("Ravi", dto.firstName());
        assertEquals("Kumar", dto.lastName());
        assertEquals("ravi@example.com", dto.email());
        assertEquals("Password@123", dto.password());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void invalidFields_ShouldFailValidation() {
        assertFalse(validator.validate(
                new UserRegisterRequestDto("", "Kumar", "ravi@example.com", "Password@123")
        ).isEmpty());
        assertFalse(validator.validate(
                new UserRegisterRequestDto("Ravi", "Kumar", "invalid-email", "Password@123")
        ).isEmpty());
        assertFalse(validator.validate(
                new UserRegisterRequestDto("Ravi", "Kumar", "ravi@example.com", "123")
        ).isEmpty());
    }
}
