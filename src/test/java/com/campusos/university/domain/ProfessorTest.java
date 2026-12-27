
package com.campusos.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProfessorTest {

    @Test
    void shouldCreateProfessorWithValidData() {
        // Arrange
        Professor professor = new Professor(
                "P001",
                "Ahmed Mohamed",
                "ahmed@university.edu",
                "CS"
        );

        // Assert
        assertAll(
                () -> assertEquals("P001", professor.getId()),
                () -> assertEquals("Ahmed Mohamed", professor.getName()),
                () -> assertEquals("ahmed@university.edu", professor.getEmail()),
                () -> assertEquals("CS", professor.getDepartmentId())
        );
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Professor(null, "Ahmed Mohamed",
                        "ahmed@university.edu", "CS")
        );
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Professor("P001", "   ",
                        "ahmed@university.edu", "CS")
        );
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () ->
                new Professor("P001", "Ahmed Mohamed",
                        "invalid-email", "CS")
        );
    }

    @Test
    void shouldRejectNullEmail() {
        assertThrows(IllegalArgumentException.class, () ->
                new Professor("P001", "Ahmed Mohamed",
                        null, "CS")
        );
    }

    @Test
    void shouldRejectBlankDepartmentId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Professor("P001", "Ahmed Mohamed",
                        "ahmed@university.edu", "   ")
        );
    }

    @Test
    void shouldUpdateEmailWithValidEmail() {
        // Arrange
        Professor professor = new Professor(
                "P001", "Ahmed Mohamed",
                "ahmed@university.edu", "CS"
        );

        // Act
        professor.updateEmail("ahmed.new@university.edu");

        // Assert
        assertEquals("ahmed.new@university.edu", professor.getEmail());
    }

    @Test
    void shouldRejectInvalidEmailWhenUpdating() {
        Professor professor = new Professor(
                "P001", "Ahmed Mohamed",
                "ahmed@university.edu", "CS"
        );

        assertThrows(IllegalArgumentException.class, () ->
                professor.updateEmail("invalid-email")
        );
    }

    @Test
    void shouldPreserveOldEmailWhenUpdateFails() {
        // Arrange
        Professor professor = new Professor(
                "P001", "Ahmed Mohamed",
                "ahmed@university.edu", "CS"
        );

        // Act
        assertThrows(IllegalArgumentException.class, () ->
                professor.updateEmail("invalid-email")
        );

        // Assert
        assertEquals("ahmed@university.edu", professor.getEmail());
    }
}
