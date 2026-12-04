package com.fundoonotes.controller;

import com.fundoonotes.dto.request.LabelRequestDto;
import com.fundoonotes.dto.response.LabelResponseDto;
import com.fundoonotes.dto.response.NoteResponseDto;
import com.fundoonotes.service.LabelService;
import com.fundoonotes.service.NoteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LabelControllerTest {

    private LabelService labelService;
    private NoteService noteService;
    private LabelController controller;

    @BeforeEach
    void setUp() {
        labelService = mock(LabelService.class);
        noteService = mock(NoteService.class);
        controller = new LabelController(labelService, noteService);
    }

    @Test
    void createLabel_ShouldReturn201Created() {
        LabelRequestDto request = new LabelRequestDto("Study");
        LabelResponseDto responseDto = new LabelResponseDto(1L, "Study");
        when(labelService.createLabel(3L, request)).thenReturn(responseDto);

        ResponseEntity<LabelResponseDto> response = controller.createLabel(3L, request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
    }

    @Test
    void getLabels_ShouldReturn200WithLabels() {
        List<LabelResponseDto> labels = List.of(new LabelResponseDto(1L, "Study"));
        when(labelService.getAllLabels(3L)).thenReturn(labels);

        ResponseEntity<List<LabelResponseDto>> response = controller.getLabels(3L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(labels, response.getBody());
    }

    @Test
    void renameLabel_ShouldReturn200WithUpdatedLabel() {
        LabelRequestDto request = new LabelRequestDto("Work");
        LabelResponseDto updated = new LabelResponseDto(1L, "Work");
        when(labelService.renameLabel(3L, 1L, request)).thenReturn(updated);

        ResponseEntity<LabelResponseDto> response = controller.renameLabel(3L, 1L, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(updated, response.getBody());
    }

    @Test
    void deleteLabel_ShouldReturn204NoContent() {
        ResponseEntity<Void> response = controller.deleteLabel(3L, 1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(labelService).deleteLabel(3L, 1L);
    }

    @Test
    void getNotesByLabel_ShouldReturn200WithNotes() {
        NoteResponseDto note = new NoteResponseDto(
                10L, "Title", "Desc", false, false, false, Instant.now(), Instant.now()
        );
        when(noteService.getNotesByLabel(3L, 1L)).thenReturn(List.of(note));

        ResponseEntity<List<NoteResponseDto>> response = controller.getNotesByLabel(3L, 1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }
}
