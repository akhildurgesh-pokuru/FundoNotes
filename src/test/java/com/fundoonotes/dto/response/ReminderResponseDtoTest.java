package com.fundoonotes.dto.response;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class ReminderResponseDtoTest {

    @Test
    void recordAccessorsAndEquality_ShouldWorkCorrectly() {
        Instant reminderAt = Instant.now().plusSeconds(600);
        ReminderResponseDto dto = new ReminderResponseDto(5L, "Reminder", "Call", reminderAt);

        assertEquals(5L, dto.noteId());
        assertEquals("Reminder", dto.title());
        assertEquals("Call", dto.description());
        assertEquals(reminderAt, dto.reminderAt());
    }
}
