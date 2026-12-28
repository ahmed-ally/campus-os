package com.campusos.university.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AcademicTermTest {

    @Test
    void shouldCreateAcademicTermWithValidData() {
        LocalDate start = LocalDate.of(2026, 9, 1);
        LocalDate end = LocalDate.of(2027, 1, 15);

        AcademicTerm term = new AcademicTerm(
                "T001", "Fall 2026", start, end
        );

        assertAll(
                () -> assertEquals("T001", term.getId()),
                () -> assertEquals("Fall 2026", term.getName()),
                () -> assertEquals(start, term.getStartDate()),
                () -> assertEquals(end, term.getEndDate())
        );
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        null,
                        "Fall 2026",
                        LocalDate.of(2026, 9, 1),
                        LocalDate.of(2027, 1, 15)
                )
        );
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        "T001",
                        "   ",
                        LocalDate.of(2026, 9, 1),
                        LocalDate.of(2027, 1, 15)
                )
        );
    }

    @Test
    void shouldRejectNullStartDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        "T001",
                        "Fall 2026",
                        null,
                        LocalDate.of(2027, 1, 15)
                )
        );
    }

    @Test
    void shouldRejectNullEndDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        "T001",
                        "Fall 2026",
                        LocalDate.of(2026, 9, 1),
                        null
                )
        );
    }

    @Test
    void shouldRejectEndDateBeforeStartDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        "T001",
                        "Fall 2026",
                        LocalDate.of(2027, 1, 15),
                        LocalDate.of(2026, 9, 1)
                )
        );
    }

    @Test
    void shouldAcceptSameStartAndEndDate() {
        LocalDate date = LocalDate.of(2026, 9, 1);

        AcademicTerm term = new AcademicTerm(
                "T001", "One-day term", date, date
        );

        assertEquals(date, term.getStartDate());
        assertEquals(date, term.getEndDate());
    }

    @Test
    void shouldRejectBlankId() {
        assertThrows(IllegalArgumentException.class, () ->
                new AcademicTerm(
                        "   ",
                        "Fall 2026",
                        LocalDate.of(2026, 9, 1),
                        LocalDate.of(2027, 1, 15)
                )
        );
    }
}