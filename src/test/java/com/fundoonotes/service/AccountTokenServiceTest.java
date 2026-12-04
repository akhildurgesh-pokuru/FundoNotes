package com.fundoonotes.service;

import com.fundoonotes.entity.AccountToken;
import com.fundoonotes.entity.AccountTokenType;
import com.fundoonotes.entity.User;
import com.fundoonotes.exception.InvalidAccountTokenException;
import com.fundoonotes.repository.AccountTokenRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountTokenServiceTest {

    @Mock
    private AccountTokenRepository tokenRepository;

    private AccountTokenService tokenService;

    @BeforeEach
    void setUp() {
        tokenService = new AccountTokenService(tokenRepository);
    }

    @Test
    void createToken_ShouldSaveHashedTokenAndReturnRawToken() {
        User user = new User();
        user.setId(1L);

        String rawToken = tokenService.createToken(
                user,
                AccountTokenType.EMAIL_VERIFICATION,
                30L
        );

        assertNotNull(rawToken);
        assertFalse(rawToken.isBlank());

        ArgumentCaptor<AccountToken> captor = ArgumentCaptor.forClass(AccountToken.class);
        verify(tokenRepository).save(captor.capture());

        AccountToken saved = captor.getValue();
        assertEquals(AccountTokenType.EMAIL_VERIFICATION, saved.getType());
        assertSame(user, saved.getUser());
        assertEquals(tokenService.hashToken(rawToken), saved.getTokenHash());
        assertNotEquals(rawToken, saved.getTokenHash());
        assertTrue(saved.getExpiresAt().isAfter(Instant.now()));
    }

    @Test
    void validateToken_ShouldReturnToken_WhenValid() {
        AccountToken token = new AccountToken();
        token.setType(AccountTokenType.PASSWORD_RESET);
        token.setUsed(false);
        token.setExpiresAt(Instant.now().plusSeconds(300));

        String raw = "sample-raw-token";
        when(tokenRepository.findByTokenHashAndType(
                tokenService.hashToken(raw),
                AccountTokenType.PASSWORD_RESET
        )).thenReturn(Optional.of(token));

        AccountToken result = tokenService.validateToken(raw, AccountTokenType.PASSWORD_RESET);

        assertSame(token, result);
    }

    @Test
    void validateToken_ShouldThrow_WhenNotFoundOrUsedOrExpired() {
        when(tokenRepository.findByTokenHashAndType(any(), eq(AccountTokenType.EMAIL_VERIFICATION)))
                .thenReturn(Optional.empty());

        assertThrows(
                InvalidAccountTokenException.class,
                () -> tokenService.validateToken("missing", AccountTokenType.EMAIL_VERIFICATION)
        );

        AccountToken usedToken = new AccountToken();
        usedToken.setUsed(true);
        usedToken.setExpiresAt(Instant.now().plusSeconds(300));

        when(tokenRepository.findByTokenHashAndType(
                tokenService.hashToken("used"),
                AccountTokenType.EMAIL_VERIFICATION
        )).thenReturn(Optional.of(usedToken));

        assertThrows(
                InvalidAccountTokenException.class,
                () -> tokenService.validateToken("used", AccountTokenType.EMAIL_VERIFICATION)
        );

        AccountToken expiredToken = new AccountToken();
        expiredToken.setUsed(false);
        expiredToken.setExpiresAt(Instant.now().minusSeconds(10));

        when(tokenRepository.findByTokenHashAndType(
                tokenService.hashToken("expired"),
                AccountTokenType.EMAIL_VERIFICATION
        )).thenReturn(Optional.of(expiredToken));

        assertThrows(
                InvalidAccountTokenException.class,
                () -> tokenService.validateToken("expired", AccountTokenType.EMAIL_VERIFICATION)
        );
    }

    @Test
    void hashToken_ShouldProduceDeterministicSha256Hex() {
        String hash1 = tokenService.hashToken("abc");
        String hash2 = tokenService.hashToken("abc");

        assertEquals(64, hash1.length());
        assertEquals(hash1, hash2);
    }
}
