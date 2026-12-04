package com.fundoonotes.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class NoteActivityAspectTest {

    private NoteActivityAspect aspect;

    @BeforeEach
    void setUp() {
        aspect = new NoteActivityAspect();
    }

    @Test
    void pointcutMethod_ShouldBeInvocable() {
        assertDoesNotThrow(() -> aspect.noteModification());
    }

    @Test
    void logSuccessfulModification_ShouldReadSignatureName() {
        JoinPoint joinPoint = mock(JoinPoint.class);
        Signature signature = mock(Signature.class);

        when(signature.getName()).thenReturn("createNote");
        when(joinPoint.getSignature()).thenReturn(signature);

        assertDoesNotThrow(() -> aspect.logSuccessfulModification(joinPoint));

        verify(joinPoint, times(1)).getSignature();
        verify(signature, times(1)).getName();
    }
}
