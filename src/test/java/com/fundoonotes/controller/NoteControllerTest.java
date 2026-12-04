package com.fundoonotes.controller;

import com.fundoonotes.dto.request.NoteRequestDto;
import com.fundoonotes.dto.request.ReminderRequestDto;
import com.fundoonotes.dto.response.NoteResponseDto;
import com.fundoonotes.dto.response.ReminderResponseDto;
import com.fundoonotes.service.NoteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NoteControllerTest {

    private NoteService noteService;
    private NoteController controller;
    private NoteResponseDto sampleNote;

    @BeforeEach
    void setUp() {
        noteService = mock(NoteService.class);
        controller = new NoteController(noteService);
        sampleNote = new NoteResponseDto(
                10L, "Title", "Desc", false, false, false, Instant.now(), Instant.now()
        );
    }

    @Test
    void crudEndpoints_ShouldDelegateToNoteService() {
        NoteRequestDto req = new NoteRequestDto("Title", "Desc");
        when(noteService.createNote(1L, req)).thenReturn(sampleNote);
        when(noteService.getAllNotes(1L)).thenReturn(List.of(sampleNote));
        when(noteService.getNoteById(1L, 10L)).thenReturn(sampleNote);
        when(noteService.updateNote(1L, 10L, req)).thenReturn(sampleNote);

        assertEquals(HttpStatus.CREATED, controller.createNote(1L, req).getStatusCode());
        assertEquals(HttpStatus.OK, controller.getAllNotes(1L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.getNoteById(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.updateNote(1L, 10L, req).getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, controller.deleteNote(1L, 10L).getStatusCode());

        verify(noteService).deleteNote(1L, 10L);
    }

    @Test
    void stateAndSearchEndpoints_ShouldDelegateToNoteService() {
        when(noteService.getArchivedNotes(1L)).thenReturn(List.of(sampleNote));
        when(noteService.getTrashedNotes(1L)).thenReturn(List.of(sampleNote));
        when(noteService.searchNotes(1L, "spring")).thenReturn(List.of(sampleNote));
        when(noteService.pinNote(1L, 10L)).thenReturn(sampleNote);
        when(noteService.unpinNote(1L, 10L)).thenReturn(sampleNote);
        when(noteService.archiveNote(1L, 10L)).thenReturn(sampleNote);
        when(noteService.unarchiveNote(1L, 10L)).thenReturn(sampleNote);
        when(noteService.moveToTrash(1L, 10L)).thenReturn(sampleNote);
        when(noteService.restoreNote(1L, 10L)).thenReturn(sampleNote);

        assertEquals(HttpStatus.OK, controller.getArchivedNotes(1L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.getTrashedNotes(1L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.searchNotes(1L, "spring").getStatusCode());
        assertEquals(HttpStatus.OK, controller.pinNote(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.unpinNote(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.archiveNote(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.unarchiveNote(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.moveToTrash(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.restoreNote(1L, 10L).getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, controller.permanentlyDeleteNote(1L, 10L).getStatusCode());

        verify(noteService).permanentlyDeleteNote(1L, 10L);
    }

    @Test
    void labelAndReminderEndpoints_ShouldDelegateToNoteService() {
        Instant reminderAt = Instant.now().plusSeconds(600);
        ReminderRequestDto reminderRequest = new ReminderRequestDto(reminderAt);
        ReminderResponseDto reminderResponse = new ReminderResponseDto(10L, "Title", "Desc", reminderAt);

        when(noteService.setReminder(1L, 10L, reminderAt)).thenReturn(reminderResponse);
        when(noteService.getUpcomingReminders(1L)).thenReturn(List.of(reminderResponse));

        assertEquals(HttpStatus.NO_CONTENT, controller.assignLabel(1L, 10L, 2L).getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, controller.removeLabel(1L, 10L, 2L).getStatusCode());

        ResponseEntity<ReminderResponseDto> setResp = controller.setReminder(1L, 10L, reminderRequest);
        assertEquals(HttpStatus.OK, setResp.getStatusCode());
        assertEquals(reminderResponse, setResp.getBody());

        ResponseEntity<List<ReminderResponseDto>> listResp = controller.getReminders(1L);
        assertEquals(HttpStatus.OK, listResp.getStatusCode());
        assertEquals(1, listResp.getBody().size());

        assertEquals(HttpStatus.NO_CONTENT, controller.removeReminder(1L, 10L).getStatusCode());

        verify(noteService).assignLabel(1L, 10L, 2L);
        verify(noteService).removeLabel(1L, 10L, 2L);
        verify(noteService).removeReminder(1L, 10L);
    }
}
