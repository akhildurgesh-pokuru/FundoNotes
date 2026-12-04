package com.fundoonotes.batch;

import com.fundoonotes.entity.Note;
import com.fundoonotes.repository.NoteRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TrashCleanupBatchConfigTest {

    private TrashCleanupBatchConfig config;

    @BeforeEach
    void setUp() {
        config = new TrashCleanupBatchConfig();
    }

    @Test
    void trashCleanupReader_ShouldCreateReaderForValidCutoff() {
        DataSource dataSource = mock(DataSource.class);
        JdbcCursorItemReader<Long> reader =
                config.trashCleanupReader(dataSource, "2026-01-01T00:00:00Z");

        assertNotNull(reader);
        assertEquals("trashCleanupReader", reader.getName());
    }

    @Test
    void trashCleanupReader_ShouldRejectInvalidCutoff() {
        DataSource dataSource = mock(DataSource.class);

        assertThrows(
                DateTimeParseException.class,
                () -> config.trashCleanupReader(dataSource, "not-an-instant")
        );
    }

    @Test
    void trashCleanupWriter_ShouldOnlyDeleteExpiredTrashedNotes() throws Exception {
        NoteRepository noteRepository = mock(NoteRepository.class);
        Instant cutoff = Instant.parse("2026-01-10T00:00:00Z");

        Note expiredNote = new Note();
        expiredNote.setId(1L);
        expiredNote.setTrashed(true);
        expiredNote.setTrashedAt(Instant.parse("2026-01-01T00:00:00Z"));

        Note activeNote = new Note();
        activeNote.setId(2L);
        activeNote.setTrashed(false);
        activeNote.setTrashedAt(Instant.parse("2026-01-01T00:00:00Z"));

        Note noTimestampNote = new Note();
        noTimestampNote.setId(3L);
        noTimestampNote.setTrashed(true);
        noTimestampNote.setTrashedAt(null);

        Note recentTrashedNote = new Note();
        recentTrashedNote.setId(4L);
        recentTrashedNote.setTrashed(true);
        recentTrashedNote.setTrashedAt(Instant.parse("2026-01-15T00:00:00Z"));

        when(noteRepository.findById(1L)).thenReturn(Optional.of(expiredNote));
        when(noteRepository.findById(2L)).thenReturn(Optional.of(activeNote));
        when(noteRepository.findById(3L)).thenReturn(Optional.of(noTimestampNote));
        when(noteRepository.findById(4L)).thenReturn(Optional.of(recentTrashedNote));
        when(noteRepository.findById(5L)).thenReturn(Optional.empty());

        ItemWriter<Long> writer =
                config.trashCleanupWriter(noteRepository, cutoff.toString());

        writer.write(new Chunk<>(List.of(1L, 2L, 3L, 4L, 5L)));

        verify(noteRepository, times(1)).delete(expiredNote);
        verify(noteRepository, never()).delete(activeNote);
        verify(noteRepository, never()).delete(noTimestampNote);
        verify(noteRepository, never()).delete(recentTrashedNote);
    }

    @Test
    void trashCleanupStepAndJob_ShouldCreateBeans() {
        JobRepository jobRepository = mock(JobRepository.class);
        PlatformTransactionManager txManager = mock(PlatformTransactionManager.class);
        @SuppressWarnings("unchecked")
        JdbcCursorItemReader<Long> reader = mock(JdbcCursorItemReader.class);
        @SuppressWarnings("unchecked")
        ItemWriter<Long> writer = mock(ItemWriter.class);

        Step step = config.trashCleanupStep(jobRepository, txManager, reader, writer);
        Job job = config.trashCleanupJob(jobRepository, step);

        assertNotNull(step);
        assertEquals("trashCleanupStep", step.getName());
        assertNotNull(job);
        assertEquals("trashCleanupJob", job.getName());
    }
}
