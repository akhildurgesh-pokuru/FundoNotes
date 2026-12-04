package com.fundoonotes.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class NoteImportControllerTest {

    private JobLauncher jobLauncher;
    private Job importNotesJob;
    private NoteImportController controller;

    @BeforeEach
    void setUp() {
        jobLauncher = mock(JobLauncher.class);
        importNotesJob = mock(Job.class);
        controller = new NoteImportController(jobLauncher, importNotesJob);
    }

    @Test
    void importNotes_ShouldRejectEmptyFile() {
        MockMultipartFile emptyFile = new MockMultipartFile(
                "file", "notes.csv", "text/csv", new byte[0]
        );

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> controller.importNotes(1L, emptyFile)
        );

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void importNotes_ShouldRejectInvalidCsvHeader() {
        MockMultipartFile badHeader = new MockMultipartFile(
                "file",
                "notes.csv",
                "text/csv",
                "wrong,header\nA,B\n".getBytes(StandardCharsets.UTF_8)
        );

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> controller.importNotes(1L, badHeader)
        );

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void importNotes_ShouldRunBatchJobAndReturnCounts_WhenValidCsv() throws Exception {
        MockMultipartFile validFile = new MockMultipartFile(
                "file",
                "notes.csv",
                "text/csv",
                "title,description\nLearn Spring,Practice Batch\n".getBytes(StandardCharsets.UTF_8)
        );

        StepExecution stepExecution = mock(StepExecution.class);
        when(stepExecution.getReadCount()).thenReturn(1L);
        when(stepExecution.getWriteCount()).thenReturn(1L);
        when(stepExecution.getFilterCount()).thenReturn(0L);

        JobExecution jobExecution = mock(JobExecution.class);
        when(jobExecution.getId()).thenReturn(55L);
        when(jobExecution.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(jobExecution.getStepExecutions()).thenReturn(List.of(stepExecution));

        when(jobLauncher.run(eq(importNotesJob), any(JobParameters.class))).thenReturn(jobExecution);

        ResponseEntity<Map<String, Object>> response = controller.importNotes(1L, validFile);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(55L, response.getBody().get("jobId"));
        assertEquals("COMPLETED", response.getBody().get("status"));
        assertEquals(1L, response.getBody().get("readCount"));
        assertEquals(1L, response.getBody().get("importedCount"));
        assertEquals(0L, response.getBody().get("filteredCount"));
    }
}
