package com.fundoonotes.messaging;

import com.fundoonotes.service.ReminderNotificationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ReminderEventConsumerTest {

    private ReminderNotificationService notificationService;
    private ReminderEventConsumer consumer;

    @BeforeEach
    void setUp() {
        notificationService = mock(ReminderNotificationService.class);
        consumer = new ReminderEventConsumer(notificationService);
    }

    @Test
    void handleReminder_ShouldInvokeNotificationService_WhenValidNoteId() {
        consumer.handleReminder("42");

        verify(notificationService, times(1)).sendDueReminder(42L);
    }

    @Test
    void handleReminder_ShouldIgnoreInvalidPayload() {
        consumer.handleReminder("not-a-number");

        verifyNoInteractions(notificationService);
    }
}
