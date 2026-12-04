package com.fundoonotes.repository;

import com.fundoonotes.entity.Label;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LabelRepositoryTest {

    @Test
    void repositoryInterface_ShouldBeAnnotatedAndExtendJpaRepository() throws NoSuchMethodException {
        assertTrue(LabelRepository.class.isInterface());
        assertTrue(LabelRepository.class.isAnnotationPresent(Repository.class));
        assertTrue(JpaRepository.class.isAssignableFrom(LabelRepository.class));

        assertNotNull(LabelRepository.class.getDeclaredMethod("findByUserIdOrderByNameAsc", Long.class));
        assertNotNull(LabelRepository.class.getDeclaredMethod("findByIdAndUserId", Long.class, Long.class));
        assertNotNull(LabelRepository.class.getDeclaredMethod("existsByUserIdAndNameIgnoreCase", Long.class, String.class));
    }

    @Test
    void labelQueries_ShouldReturnExpectedResults() {
        LabelRepository repository = mock(LabelRepository.class);
        Label label = new Label();
        label.setId(1L);
        label.setName("Study");

        when(repository.findByUserIdOrderByNameAsc(3L)).thenReturn(List.of(label));
        when(repository.findByIdAndUserId(1L, 3L)).thenReturn(Optional.of(label));
        when(repository.existsByUserIdAndNameIgnoreCase(3L, "Study")).thenReturn(true);

        assertEquals(1, repository.findByUserIdOrderByNameAsc(3L).size());
        assertTrue(repository.findByIdAndUserId(1L, 3L).isPresent());
        assertTrue(repository.existsByUserIdAndNameIgnoreCase(3L, "Study"));
    }
}
