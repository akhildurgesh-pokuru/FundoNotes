package com.fundoonotes.entity;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void defaultsAndAccessors_ShouldBehaveCorrectly() {
        User user = new User();
        user.setId(1L);
        Label label = new Label();
        label.setId(2L);

        Note note = new Note();
        assertFalse(note.isPinned());
        assertFalse(note.isArchived());
        assertFalse(note.isTrashed());
        assertNotNull(note.getLabels());
        assertTrue(note.getLabels().isEmpty());

        Instant now = Instant.now();
        note.setId(5L);
        note.setTitle("Title");
        note.setDescription("Desc");
        note.setPinned(true);
        note.setArchived(true);
        note.setTrashed(true);
        note.setTrashedAt(now);
        note.setReminderAt(now.plusSeconds(300));
        note.setReminderSentAt(now);
        note.setUser(user);
        note.setLabels(Set.of(label));

        assertEquals(5L, note.getId());
        assertEquals("Title", note.getTitle());
        assertEquals("Desc", note.getDescription());
        assertTrue(note.isPinned());
        assertTrue(note.isArchived());
        assertTrue(note.isTrashed());
        assertEquals(now, note.getTrashedAt());
        assertEquals(now.plusSeconds(300), note.getReminderAt());
        assertEquals(now, note.getReminderSentAt());
        assertSame(user, note.getUser());
        assertEquals(1, note.getLabels().size());

        note.setLabels(null);
        assertNotNull(note.getLabels());
        assertTrue(note.getLabels().isEmpty());
    }

    @Test
    void lifecycleCallbacks_ShouldPopulateAndRefreshTimestamps() {
        Note note = new Note();
        note.onCreate();

        assertNotNull(note.getCreatedAt());
        assertNotNull(note.getUpdatedAt());

        Instant initialCreated = note.getCreatedAt();
        note.onUpdate();

        assertEquals(initialCreated, note.getCreatedAt());
        assertFalse(note.getUpdatedAt().isBefore(initialCreated));
    }
}
