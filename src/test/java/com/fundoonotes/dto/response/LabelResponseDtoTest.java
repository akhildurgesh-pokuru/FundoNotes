package com.fundoonotes.dto.response;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import static org.junit.jupiter.api.Assertions.*;

class LabelResponseDtoTest {

    @Test
    void recordFieldsAndSerialization_ShouldWorkCorrectly() throws Exception {
        LabelResponseDto dto = new LabelResponseDto(1L, "Work");

        assertEquals(1L, dto.id());
        assertEquals("Work", dto.name());
        assertInstanceOf(Serializable.class, dto);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(dto);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            LabelResponseDto deserialized = (LabelResponseDto) ois.readObject();
            assertEquals(dto, deserialized);
        }
    }
}
