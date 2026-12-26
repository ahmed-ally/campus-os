package com.campusos.university.domain;

import com.campusos.university.domain.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



class StudentTest {

@Test
void shouldCreateStudentWithValidData() {
    Student student = new Student(
        "STU-1001",
        "Ahmed Mohamed",
        "ahmed@example.com",
        3.5
    );

    assertEquals("STU-1001", student.getId());
    assertEquals("Ahmed Mohamed", student.getFullName());
    assertEquals("ahmed@example.com", student.getEmail());
    assertEquals(3.5, student.getGpa());
}

@Test
void shouldRejectInvalidEmail() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Student(
            "STU-1001",
            "Ahmed Mohamed",
            "invalid-email",
            3.5
        );
    });
}

@Test
void shouldRejectInvalidGpa(){
    assertThrows(IllegalArgumentException.class, () -> {
        new Student(
            "STU-1001",
            "Ahmed Mohamed",
            "invalid-email",
            4.5
        );
    });
}

@Test 
void shouldAcceptMaximumGpa(){
    Student student = new Student(
        "STU-1001",
        "Ahmed Mohamed",
        "ahmed@example.com",
        4.0
    );
    assertEquals(4.0, student.getGpa());

}
    

@Test
void shouldUpdateEmailWithValidEmail(){
    Student student = new Student(
        "STU-1001",
        "Ahmed Mohamed",
        "ahmed@example.com",
        3.0
    );
    student.updateEmail("ahmed2@example.com");
    assertEquals("ahmed2@example.com", student.getEmail());
}


@Test 
void shouldRejectInvalidEmailWhenUpdating(){
    Student student = new Student(
        "STU-1001",
        "Ahmed Mohamed",
        "ahmed@example.com",
        3.0
    );

    assertThrows(IllegalArgumentException.class, () -> {
        student.updateEmail("ahmed3example.com");
    });

    assertEquals("ahmed@example.com", student.getEmail());
}

}
