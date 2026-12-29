
package com.campusos.registration.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationTest {

    private final LocalDate registrationDate =
            LocalDate.of(2026, 12, 29);

    @Test
    void shouldCreateRegistrationWithValidData() {
        Registration registration = new Registration(
                "R001", "S001", "C001", "T001", registrationDate
        );

        assertEquals("R001", registration.getId());
        assertEquals("S001", registration.getStudentId());
        assertEquals("C001", registration.getCourseId());
        assertEquals("T001", registration.getAcademicTermId());
        assertEquals(registrationDate, registration.getRegistrationDate());
    }

    @Test
    void shouldStartWithRegisteredStatus() {
        Registration registration = new Registration(
                "R001", "S001", "C001", "T001", registrationDate
        );

        assertEquals(RegistrationStatus.REGISTERED, registration.getStatus());
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Registration(null, "S001", "C001", "T001", registrationDate)
        );
    }

    @Test
    void shouldRejectBlankStudentId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Registration("R001", " ", "C001", "T001", registrationDate)
        );
    }

    @Test
    void shouldRejectNullCourseId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Registration("R001", "S001", null, "T001", registrationDate)
        );
    }

    @Test
    void shouldRejectBlankAcademicTermId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Registration("R001", "S001", "C001", " ", registrationDate)
        );
    }

    @Test
    void shouldRejectNullRegistrationDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new Registration("R001", "S001", "C001", "T001", null)
        );
    }

    @Test
    void shouldDropRegistration() {
        Registration registration = new Registration(
                "R001", "S001", "C001", "T001", registrationDate
        );

        registration.drop();

        assertEquals(RegistrationStatus.DROPPED, registration.getStatus());
    }

    @Test
    void shouldRejectDroppingAlreadyDroppedRegistration() {
        Registration registration = new Registration(
                "R001", "S001", "C001", "T001", registrationDate
        );

        registration.drop();

        assertThrows(IllegalStateException.class, registration::drop);
    }
}
