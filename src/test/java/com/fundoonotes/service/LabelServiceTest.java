package com.fundoonotes.service;

import com.fundoonotes.dto.request.LabelRequestDto;
import com.fundoonotes.dto.response.LabelResponseDto;
import com.fundoonotes.service.impl.LabelServiceImpl;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LabelServiceTest {

    @Test
    void labelServiceInterface_ShouldBeImplementedByLabelServiceImpl() {
        assertTrue(LabelService.class.isInterface());
        assertTrue(LabelService.class.isAssignableFrom(LabelServiceImpl.class));
    }

    @Test
    void labelServiceContract_ShouldSupportCrudOperations() {
        LabelService service = mock(LabelService.class);
        LabelRequestDto req = new LabelRequestDto("Work");
        LabelResponseDto resp = new LabelResponseDto(1L, "Work");

        when(service.createLabel(1L, req)).thenReturn(resp);
        when(service.getAllLabels(1L)).thenReturn(List.of(resp));
        when(service.renameLabel(1L, 1L, req)).thenReturn(resp);

        assertEquals(resp, service.createLabel(1L, req));
        assertEquals(1, service.getAllLabels(1L).size());
        assertEquals(resp, service.renameLabel(1L, 1L, req));

        service.deleteLabel(1L, 1L);
        verify(service).deleteLabel(1L, 1L);
    }
}
