package com.fundoonotes.batch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteImportRowTest {

    @Test
    void recordAccessorsAndEquality_ShouldWorkCorrectly() {
        NoteImportRow row1 = new NoteImportRow("Title", "Description");
        NoteImportRow row2 = new NoteImportRow("Title", "Description");
        NoteImportRow row3 = new NoteImportRow("Other", "Description");

        assertEquals("Title", row1.title());
        assertEquals("Description", row1.description());
        assertEquals(row1, row2);
        assertEquals(row1.hashCode(), row2.hashCode());
        assertNotEquals(row1, row3);
        assertTrue(row1.toString().contains("Title"));
    }
}
