package com.fundoonotes.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmailServiceTest {

    private JavaMailSender mailSender;
    private EmailService emailService;

    @BeforeEach
    void setUp() {
        mailSender = mock(JavaMailSender.class);
        emailService = new EmailService(mailSender, "http://localhost:8080");
    }

    @Test
    void sendVerificationEmail_ShouldSendExpectedMessage() {
        emailService.sendVerificationEmail("user@example.com", "verify-123");

        ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());

        SimpleMailMessage msg = captor.getValue();
        assertEquals("no-reply@fundoonotes.local", msg.getFrom());
        assertArrayEquals(new String[]{"user@example.com"}, msg.getTo());
        assertEquals("Verify your Fundoo Notes account", msg.getSubject());
        assertNotNull(msg.getText());
        assertTrue(msg.getText().contains("http://localhost:8080/api/users/verify-email?token=verify-123"));
    }

    @Test
    void sendPasswordResetEmail_ShouldSendExpectedMessage() {
        emailService.sendPasswordResetEmail("user@example.com", "reset-456");

        ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());

        SimpleMailMessage msg = captor.getValue();
        assertEquals("no-reply@fundoonotes.local", msg.getFrom());
        assertArrayEquals(new String[]{"user@example.com"}, msg.getTo());
        assertEquals("Reset your Fundoo Notes password", msg.getSubject());
        assertNotNull(msg.getText());
        assertTrue(msg.getText().contains("http://localhost:8080/reset-password?token=reset-456"));
    }
}
