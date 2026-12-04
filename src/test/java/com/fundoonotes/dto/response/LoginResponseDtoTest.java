package com.fundoonotes.dto.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginResponseDtoTest {

    @Test
    void recordAccessorsAndEquality_ShouldWorkCorrectly() {
        LoginResponseDto dto = new LoginResponseDto("jwt-token", "Bearer", 86400L, "Login successful");
        LoginResponseDto copy = new LoginResponseDto("jwt-token", "Bearer", 86400L, "Login successful");

        assertEquals("jwt-token", dto.token());
        assertEquals("Bearer", dto.tokenType());
        assertEquals(86400L, dto.expiresIn());
        assertEquals("Login successful", dto.message());
        assertEquals(dto, copy);
        assertEquals(dto.hashCode(), copy.hashCode());
    }
}
