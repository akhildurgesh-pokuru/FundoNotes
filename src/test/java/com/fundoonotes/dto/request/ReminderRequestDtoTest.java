package com.fundoonotes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class ReminderRequestDtoTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void futureReminder_ShouldPassValidation() {
        Instant future = Instant.now().plusSeconds(3600);
        ReminderRequestDto dto = new ReminderRequestDto(future);
        assertEquals(future, dto.reminderAt());
        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void nullOrPastReminder_ShouldFailValidation() {
        assertFalse(validator.validate(new ReminderRequestDto(null)).isEmpty());
        assertFalse(validator.validate(new ReminderRequestDto(Instant.now().minusSeconds(60))).isEmpty());
    }
}
