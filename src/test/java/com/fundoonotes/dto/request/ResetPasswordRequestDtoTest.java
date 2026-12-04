package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResetPasswordRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void validResetRequest_ShouldPassValidation() {
        ResetPasswordRequestDto dto = new ResetPasswordRequestDto("reset-token", "Password@123");
        assertEquals("reset-token", dto.token());
        assertEquals("Password@123", dto.newPassword());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void blankTokenOrShortPassword_ShouldFailValidation() {
        assertFalse(validator.validate(new ResetPasswordRequestDto("", "Password@123")).isEmpty());
        assertFalse(validator.validate(new ResetPasswordRequestDto("tok", "short")).isEmpty());
    }
}
