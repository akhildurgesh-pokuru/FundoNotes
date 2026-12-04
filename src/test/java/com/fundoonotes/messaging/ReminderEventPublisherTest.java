package com.fundoonotes.messaging;

import com.fundoonotes.config.RabbitMqConfig;
import com.fundoonotes.entity.Note;
import com.fundoonotes.repository.NoteRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ReminderEventPublisherTest {

    private NoteRepository noteRepository;
    private RabbitTemplate rabbitTemplate;
    private ReminderEventPublisher publisher;

    @BeforeEach
    void setUp() {
        noteRepository = mock(NoteRepository.class);
        rabbitTemplate = mock(RabbitTemplate.class);
        publisher = new ReminderEventPublisher(noteRepository, rabbitTemplate);
    }

    @Test
    void publishDueReminders_ShouldPublishEachDueNoteId() {
        Note note1 = new Note();
        note1.setId(10L);
        Note note2 = new Note();
        note2.setId(20L);

        when(noteRepository.findDueUnsentReminders(any(Instant.class)))
                .thenReturn(List.of(note1, note2));

        publisher.publishDueReminders();

        verify(rabbitTemplate).convertAndSend(
                RabbitMqConfig.REMINDER_EXCHANGE,
                RabbitMqConfig.REMINDER_ROUTING_KEY,
                "10"
        );
        verify(rabbitTemplate).convertAndSend(
                RabbitMqConfig.REMINDER_EXCHANGE,
                RabbitMqConfig.REMINDER_ROUTING_KEY,
                "20"
        );
    }

    @Test
    void publishDueReminders_ShouldNotPublish_WhenNoDueNotes() {
        when(noteRepository.findDueUnsentReminders(any(Instant.class)))
                .thenReturn(List.of());

        publisher.publishDueReminders();

        verifyNoInteractions(rabbitTemplate);
    }
}
