package com.fundoonotes.security;

import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class TokenUtilTest {

    private static final String TEST_SECRET = Base64.getEncoder().encodeToString(
            "0123456789abcdef0123456789abcdef".getBytes(StandardCharsets.UTF_8)
    );

    private TokenUtil tokenUtil;

    @BeforeEach
    void setUp() {
        tokenUtil = new TokenUtil(TEST_SECRET, 86_400_000L);
    }

    @Test
    void generateAndExtractUserId_ShouldRoundTripUserId() {
        String token = tokenUtil.generateToken(42L);

        assertNotNull(token);
        assertEquals(42L, tokenUtil.extractUserId(token));
    }

    @Test
    void getExpirationSeconds_ShouldConvertMillisecondsToSeconds() {
        assertEquals(86_400L, tokenUtil.getExpirationSeconds());
    }

    @Test
    void extractUserId_ShouldRejectTamperedOrExpiredToken() {
        String token = tokenUtil.generateToken(42L);
        String tampered = token + "x";

        assertThrows(JwtException.class, () -> tokenUtil.extractUserId(tampered));

        TokenUtil expiredUtil = new TokenUtil(TEST_SECRET, -1000L);
        String expiredToken = expiredUtil.generateToken(42L);
        assertThrows(JwtException.class, () -> tokenUtil.extractUserId(expiredToken));
    }
}
