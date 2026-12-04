package com.fundoonotes.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import java.lang.reflect.Method;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void handleDuplicateUser_ShouldReturn409Conflict() {
        ResponseEntity<Map<String, Object>> response = handler.handleDuplicateUser(
                new UserAlreadyExistsException("Email already exists")
        );

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().get("statusCode"));
        assertEquals("Email already exists", response.getBody().get("message"));
    }

    @Test
    void handleValidation_ShouldReturn400WithFieldErrors() throws Exception {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "target");
        bindingResult.addError(new FieldError("target", "email", "Enter a valid email"));

        Method dummyMethod = GlobalExceptionHandlerTest.class.getDeclaredMethod("dummyTarget", String.class);
        MethodParameter parameter = new MethodParameter(dummyMethod, 0);
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(parameter, bindingResult);

        ResponseEntity<Map<String, Object>> response = handler.handleValidation(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().get("statusCode"));
        assertEquals("Validation failed", response.getBody().get("message"));

        @SuppressWarnings("unchecked")
        Map<String, String> errors = (Map<String, String>) response.getBody().get("errors");
        assertEquals("Enter a valid email", errors.get("email"));
    }

    @Test
    void handleDataConflict_ShouldReturn409Conflict() {
        ResponseEntity<Map<String, Object>> response = handler.handleDataConflict(
                new DataIntegrityViolationException("duplicate")
        );

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Registration conflicts with existing data", response.getBody().get("message"));
    }

    @Test
    void handleInvalidCredentials_ShouldReturn401Unauthorized() {
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidCredentials(
                new InvalidCredentialsException("Invalid credentials")
        );

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(401, response.getBody().get("statusCode"));
    }

    @Test
    void handleUserNotFound_ShouldReturn404NotFound() {
        ResponseEntity<Map<String, Object>> response = handler.handleUserNotFound(
                new UserNotFoundException("User not found")
        );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().get("statusCode"));
    }

    @Test
    void handleInvalidAccountToken_ShouldReturn400BadRequest() {
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidAccountToken(
                new InvalidAccountTokenException("Invalid token")
        );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().get("statusCode"));
    }

    @Test
    void handleNoteNotFound_ShouldReturn404NotFound() {
        ResponseEntity<Map<String, Object>> response = handler.handleNoteNotFound(
                new NoteNotFoundException("Note not found")
        );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().get("statusCode"));
    }

    @Test
    void handleInvalidNoteState_ShouldReturn400BadRequest() {
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidNoteState(
                new InvalidNoteStateException("Invalid note state")
        );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().get("statusCode"));
    }

    @SuppressWarnings("unused")
    private void dummyTarget(String value) {
    }
}
