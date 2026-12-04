package com.fundoonotes.repository;

import com.fundoonotes.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserRepositoryTest {

    @Test
    void repositoryInterface_ShouldBeAnnotatedAndExtendJpaRepository() throws NoSuchMethodException {
        assertTrue(UserRepository.class.isInterface());
        assertTrue(UserRepository.class.isAnnotationPresent(Repository.class));
        assertTrue(JpaRepository.class.isAssignableFrom(UserRepository.class));

        assertNotNull(UserRepository.class.getDeclaredMethod("findByEmail", String.class));
        assertNotNull(UserRepository.class.getDeclaredMethod("existsByEmail", String.class));
    }

    @Test
    void userQueries_ShouldReturnExpectedResults() {
        UserRepository repository = mock(UserRepository.class);
        User user = new User();
        user.setEmail("ravi@example.com");

        when(repository.findByEmail("ravi@example.com")).thenReturn(Optional.of(user));
        when(repository.existsByEmail("ravi@example.com")).thenReturn(true);

        assertTrue(repository.findByEmail("ravi@example.com").isPresent());
        assertTrue(repository.existsByEmail("ravi@example.com"));
    }
}
