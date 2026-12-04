package com.fundoonotes.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class NoteExportControllerTest {

    private JobLauncher jobLauncher;
    private Job exportNotesJob;
    private NoteExportController controller;

    @BeforeEach
    void setUp() {
        jobLauncher = mock(JobLauncher.class);
        exportNotesJob = mock(Job.class);
        controller = new NoteExportController(jobLauncher, exportNotesJob);
    }

    @Test
    void exportNotes_ShouldReturnCsvAttachment_WhenJobCompletes() throws Exception {
        JobExecution execution = mock(JobExecution.class);
        when(execution.getStatus()).thenReturn(BatchStatus.COMPLETED);

        when(jobLauncher.run(eq(exportNotesJob), any(JobParameters.class)))
                .thenAnswer(invocation -> {
                    JobParameters params = invocation.getArgument(1);
                    String outputFile = params.getString("outputFile");
                    assertNotNull(outputFile);
                    assertEquals("3", params.getString("userId"));
                    Files.writeString(Path.of(outputFile), "id,title,description,pinned\n1,Note,Body,false\n");
                    return execution;
                });

        ResponseEntity<byte[]> response = controller.exportNotes(3L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        String csv = new String(response.getBody(), StandardCharsets.UTF_8);
        assertTrue(csv.contains("id,title,description,pinned"));
        assertTrue(response.getHeaders().getFirst(HttpHeaders.CONTENT_DISPOSITION).contains("fundoo-notes.csv"));
    }

    @Test
    void exportNotes_ShouldThrow500_WhenJobFails() throws Exception {
        JobExecution execution = mock(JobExecution.class);
        when(execution.getStatus()).thenReturn(BatchStatus.FAILED);
        when(jobLauncher.run(eq(exportNotesJob), any(JobParameters.class))).thenReturn(execution);

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> controller.exportNotes(3L)
        );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, ex.getStatusCode());
    }
}
