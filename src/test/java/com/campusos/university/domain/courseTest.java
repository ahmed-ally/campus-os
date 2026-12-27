package com.campusos.university.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class courseTest {
    @Test 
    void shouldCreateCourseWithValidData(){
        Course course = new Course(
        "CS101",
        "Data Structures",
        3,
        100,
        "CS"
    );

     assertEquals("CS101", course.getId());
    assertEquals("Data Structures", course.getName());
    assertEquals(3, course.getCreditHours());
    assertEquals(100, course.getCapacity());
    assertEquals("CS", course.getDepartmentId());
    }


    @Test
    void shouldRejectNullId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course(null, "Data Structures", 3, 100, "CS")
        );
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "   ", 3, 100, "CS")
        );
    }

    @Test
    void shouldRejectNullDepartmentId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "Data Structures", 3, 100, null)
        );
    }

    @Test
    void shouldRejectZeroCreditHours() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "Data Structures", 0, 100, "CS")
        );
    }

    @Test
    void shouldRejectNegativeCreditHours() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "Data Structures", -1, 100, "CS")
        );
    }

    @Test
    void shouldRejectZeroCapacity() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "Data Structures", 3, 0, "CS")
        );
    }

    @Test
    void shouldRejectNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () ->
            new Course("CS101", "Data Structures", 3, -1, "CS")
        );
    }


}
