package com.fundoonotes.dto.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserResponseDtoTest {

    @Test
    void recordAccessorsAndEquality_ShouldWorkCorrectly() {
        UserResponseDto dto = new UserResponseDto(
                1L, "Ravi", "Kumar", "ravi@example.com", "Success"
        );

        assertEquals(1L, dto.id());
        assertEquals("Ravi", dto.firstName());
        assertEquals("Kumar", dto.lastName());
        assertEquals("ravi@example.com", dto.email());
        assertEquals("Success", dto.message());
    }
}
