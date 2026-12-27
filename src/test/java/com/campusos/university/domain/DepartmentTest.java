
package com.campusos.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    @Test
    void shouldCreateDepartmentWithValidData() {
        // Arrange
        Department department = new Department(
                "CS",
                "Computer Science"
        );

        // Assert
        assertEquals("CS", department.getId());
        assertEquals("Computer Science", department.getName());
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Department(null, "Computer Science")
        );
    }

    @Test
    void shouldRejectBlankId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Department("   ", "Computer Science")
        );
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Department("CS", null)
        );
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Department("CS", "   ")
        );
    }

    @Test
    void shouldReturnCorrectDepartmentData() {
        // Arrange
        Department department = new Department(
                "IS",
                "Information Systems"
        );

        // Assert
        assertAll(
                () -> assertEquals("IS", department.getId()),
                () -> assertEquals("Information Systems", department.getName())
        );
    }
}
