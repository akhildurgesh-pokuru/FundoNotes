package com.fundoonotes.batch;

import com.fundoonotes.entity.Note;
import com.fundoonotes.entity.User;
import com.fundoonotes.repository.NoteRepository;
import com.fundoonotes.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.transaction.PlatformTransactionManager;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NoteImportBatchConfigTest {

    private NoteImportBatchConfig config;

    @BeforeEach
    void setUp() {
        config = new NoteImportBatchConfig();
    }

    @Test
    void noteCsvReader_ShouldReadRowsSkippingHeader() throws Exception {
        Path csvFile = Files.createTempFile("uc14-import-test-", ".csv");
        Files.writeString(csvFile, "title,description\nFirst Note,First Desc\nSecond Note,Second Desc\n");

        try {
            FlatFileItemReader<NoteImportRow> reader =
                    config.noteCsvReader(csvFile.toString());

            reader.open(new ExecutionContext());
            try {
                NoteImportRow first = reader.read();
                NoteImportRow second = reader.read();
                NoteImportRow third = reader.read();

                assertEquals(new NoteImportRow("First Note", "First Desc"), first);
                assertEquals(new NoteImportRow("Second Note", "Second Desc"), second);
                assertNull(third);
            } finally {
                reader.close();
            }
        } finally {
            Files.deleteIfExists(csvFile);
        }
    }

    @Test
    void noteProcessor_ShouldReturnProcessorWhenUserExists() {
        UserRepository userRepository = mock(UserRepository.class);
        User user = new User();
        user.setId(7L);

        when(userRepository.findById(7L)).thenReturn(Optional.of(user));

        ItemProcessor<NoteImportRow, Note> processor =
                config.noteProcessor("7", userRepository);

        assertInstanceOf(NoteImportProcessor.class, processor);
    }

    @Test
    void noteProcessor_ShouldThrowWhenUserNotFound() {
        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> config.noteProcessor("99", userRepository)
        );
    }

    @Test
    void noteWriter_ShouldSaveEachNoteInChunk() throws Exception {
        NoteRepository noteRepository = mock(NoteRepository.class);
        ItemWriter<Note> writer = config.noteWriter(noteRepository);

        Note note1 = new Note();
        note1.setTitle("Note 1");
        Note note2 = new Note();
        note2.setTitle("Note 2");

        writer.write(new Chunk<>(List.of(note1, note2)));

        verify(noteRepository).save(note1);
        verify(noteRepository).save(note2);
    }

    @Test
    void importNotesStepAndJob_ShouldCreateBeans() {
        JobRepository jobRepository = mock(JobRepository.class);
        PlatformTransactionManager txManager = mock(PlatformTransactionManager.class);
        @SuppressWarnings("unchecked")
        FlatFileItemReader<NoteImportRow> reader = mock(FlatFileItemReader.class);
        @SuppressWarnings("unchecked")
        ItemProcessor<NoteImportRow, Note> processor = mock(ItemProcessor.class);
        @SuppressWarnings("unchecked")
        ItemWriter<Note> writer = mock(ItemWriter.class);

        Step step = config.importNotesStep(jobRepository, txManager, reader, processor, writer);
        Job job = config.importNotesJob(jobRepository, step);

        assertNotNull(step);
        assertEquals("importNotesStep", step.getName());
        assertNotNull(job);
        assertEquals("importNotesJob", job.getName());
    }
}
