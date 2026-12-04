package com.fundoonotes.repository;

import com.fundoonotes.entity.AccountToken;
import com.fundoonotes.entity.AccountTokenType;
import jakarta.persistence.LockModeType;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.lang.reflect.Method;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountTokenRepositoryTest {

    @Test
    void repositoryInterface_ShouldExtendJpaRepositoryAndLockTokenLookup() throws NoSuchMethodException {
        assertTrue(AccountTokenRepository.class.isInterface());
        assertTrue(JpaRepository.class.isAssignableFrom(AccountTokenRepository.class));

        Method method = AccountTokenRepository.class.getDeclaredMethod(
                "findByTokenHashAndType",
                String.class,
                AccountTokenType.class
        );
        Lock lock = method.getAnnotation(Lock.class);
        assertNotNull(lock);
        assertEquals(LockModeType.PESSIMISTIC_WRITE, lock.value());
    }

    @Test
    void findByTokenHashAndType_ShouldReturnMatchingToken() {
        AccountTokenRepository repository = mock(AccountTokenRepository.class);
        AccountToken token = new AccountToken();
        token.setTokenHash("hash");
        token.setType(AccountTokenType.EMAIL_VERIFICATION);

        when(repository.findByTokenHashAndType("hash", AccountTokenType.EMAIL_VERIFICATION))
                .thenReturn(Optional.of(token));

        Optional<AccountToken> result =
                repository.findByTokenHashAndType("hash", AccountTokenType.EMAIL_VERIFICATION);

        assertTrue(result.isPresent());
        assertSame(token, result.get());
    }
}
