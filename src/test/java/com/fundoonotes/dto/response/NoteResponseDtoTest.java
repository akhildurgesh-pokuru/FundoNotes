package com.fundoonotes.dto.response;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class NoteResponseDtoTest {

    @Test
    void recordAccessorsAndEquality_ShouldWorkCorrectly() {
        Instant now = Instant.now();
        NoteResponseDto dto = new NoteResponseDto(
                10L, "Title", "Desc", true, false, false, now, now
        );

        assertEquals(10L, dto.id());
        assertEquals("Title", dto.title());
        assertEquals("Desc", dto.description());
        assertTrue(dto.pinned());
        assertFalse(dto.archived());
        assertFalse(dto.trashed());
        assertEquals(now, dto.createdAt());
        assertEquals(now, dto.updatedAt());
    }
}
