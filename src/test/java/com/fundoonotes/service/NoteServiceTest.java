package com.fundoonotes.service;

import com.fundoonotes.dto.request.NoteRequestDto;
import com.fundoonotes.dto.response.NoteResponseDto;
import com.fundoonotes.service.impl.NoteServiceImpl;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NoteServiceTest {

    @Test
    void noteServiceInterface_ShouldBeImplementedByNoteServiceImpl() {
        assertTrue(NoteService.class.isInterface());
        assertTrue(NoteService.class.isAssignableFrom(NoteServiceImpl.class));
    }

    @Test
    void noteServiceContract_ShouldExposeNoteLifecycleMethods() {
        NoteService service = mock(NoteService.class);
        NoteRequestDto req = new NoteRequestDto("Title", "Desc");
        NoteResponseDto resp = new NoteResponseDto(
                1L, "Title", "Desc", false, false, false, Instant.now(), Instant.now()
        );

        when(service.createNote(1L, req)).thenReturn(resp);
        when(service.getAllNotes(1L)).thenReturn(List.of(resp));

        assertEquals(resp, service.createNote(1L, req));
        assertEquals(1, service.getAllNotes(1L).size());
    }
}
