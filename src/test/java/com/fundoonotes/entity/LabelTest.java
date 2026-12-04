package com.fundoonotes.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LabelTest {

    @Test
    void gettersAndSetters_ShouldStoreAndReturnFields() {
        User user = new User();
        user.setId(2L);

        Label label = new Label();
        label.setId(10L);
        label.setName("Personal");
        label.setUser(user);

        assertEquals(10L, label.getId());
        assertEquals("Personal", label.getName());
        assertSame(user, label.getUser());
    }
}
