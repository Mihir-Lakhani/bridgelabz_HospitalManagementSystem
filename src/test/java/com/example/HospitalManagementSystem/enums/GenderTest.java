/*
 * Checks the gender values used in patient JSON.
 */
package com.example.HospitalManagementSystem.enums;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GenderTest {
    @Test
    void acceptsTheAssignmentExample() {
        assertEquals(Gender.MALE, Gender.fromString("Male"));
    }

    @Test
    void rejectsUnknownGender() {
        assertThrows(IllegalArgumentException.class, () -> Gender.fromString("unknown"));
    }
}
