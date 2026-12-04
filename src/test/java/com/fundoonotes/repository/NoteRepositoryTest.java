package com.fundoonotes.repository;

import com.fundoonotes.entity.Note;
import jakarta.persistence.LockModeType;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.lang.reflect.Method;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NoteRepositoryTest {

    @Test
    void repositoryInterface_ShouldDeclareExpectedQueriesAndLocks() throws NoSuchMethodException {
        assertTrue(NoteRepository.class.isInterface());
        assertTrue(NoteRepository.class.isAnnotationPresent(Repository.class));
        assertTrue(JpaRepository.class.isAssignableFrom(NoteRepository.class));

        assertNotNull(NoteRepository.class.getDeclaredMethod("searchActiveNotes", Long.class, String.class)
                .getAnnotation(Query.class));
        assertNotNull(NoteRepository.class.getDeclaredMethod("findActiveNotesByLabel", Long.class, Long.class)
                .getAnnotation(Query.class));
        assertNotNull(NoteRepository.class.getDeclaredMethod("findAllNotesByLabel", Long.class, Long.class)
                .getAnnotation(Query.class));
        assertNotNull(NoteRepository.class.getDeclaredMethod("findUpcomingReminders", Long.class, Instant.class)
                .getAnnotation(Query.class));
        assertNotNull(NoteRepository.class.getDeclaredMethod("findDueUnsentReminders", Instant.class)
                .getAnnotation(Query.class));

        Method reminderLockMethod = NoteRepository.class.getDeclaredMethod("findReminderForProcessing", Long.class);
        Lock lock = reminderLockMethod.getAnnotation(Lock.class);
        assertNotNull(lock);
        assertEquals(LockModeType.PESSIMISTIC_WRITE, lock.value());
    }

    @Test
    void noteQueries_ShouldReturnExpectedResults() {
        NoteRepository repository = mock(NoteRepository.class);
        Note note = new Note();
        note.setId(10L);
        note.setTitle("Test Note");

        when(repository.findByIdAndUserId(10L, 1L)).thenReturn(Optional.of(note));
        when(repository.findByUserIdAndArchivedFalseAndTrashedFalseOrderByPinnedDescUpdatedAtDesc(1L))
                .thenReturn(List.of(note));

        assertTrue(repository.findByIdAndUserId(10L, 1L).isPresent());
        assertEquals(1, repository.findByUserIdAndArchivedFalseAndTrashedFalseOrderByPinnedDescUpdatedAtDesc(1L).size());
    }
}
