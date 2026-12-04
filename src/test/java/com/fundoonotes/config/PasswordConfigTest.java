package com.fundoonotes.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordConfigTest {

    @Test
    void passwordEncoder_ShouldReturnBCryptEncoderThatHashesAndMatches() {
        PasswordConfig config = new PasswordConfig();
        PasswordEncoder encoder = config.passwordEncoder();

        assertInstanceOf(BCryptPasswordEncoder.class, encoder);
        String encoded = encoder.encode("Secret@123");
        assertNotEquals("Secret@123", encoded);
        assertTrue(encoder.matches("Secret@123", encoded));
        assertFalse(encoder.matches("Wrong@123", encoded));
    }
}
