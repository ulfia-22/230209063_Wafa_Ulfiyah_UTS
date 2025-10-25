package com.siakad.uts.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentTest {
    private Enrollment enrollment;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        now = LocalDateTime.now();
        enrollment = new Enrollment(
                "ENR001",
                "STU001",
                "IF101",
                now,
                "PENDING"
        );
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("STU001", enrollment.getStudentId());
        assertEquals("IF101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testSetters() {
        LocalDateTime newDate = LocalDateTime.of(2025, 10, 26, 12, 0);

        enrollment.setEnrollmentId("ENR002");
        enrollment.setStudentId("STU999");
        enrollment.setCourseCode("IF202");
        enrollment.setEnrollmentDate(newDate);
        enrollment.setStatus("APPROVED");

        assertEquals("ENR002", enrollment.getEnrollmentId());
        assertEquals("STU999", enrollment.getStudentId());
        assertEquals("IF202", enrollment.getCourseCode());
        assertEquals(newDate, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testDefaultConstructor() {
        Enrollment empty = new Enrollment();

        assertNull(empty.getEnrollmentId());
        assertNull(empty.getStudentId());
        assertNull(empty.getCourseCode());
        assertNull(empty.getEnrollmentDate());
        assertNull(empty.getStatus());
    }

    @Test
    void testStatusValues() {
        enrollment.setStatus("APPROVED");
        assertEquals("APPROVED", enrollment.getStatus());

        enrollment.setStatus("REJECTED");
        assertEquals("REJECTED", enrollment.getStatus());

        enrollment.setStatus("PENDING");
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testEnrollmentDateNotNull() {
        assertNotNull(enrollment.getEnrollmentDate(),
                "Tanggal pendaftaran seharusnya tidak null jika diatur dengan benar");
    }

    @Test
    void testModifyEnrollmentDate() {
        LocalDateTime later = now.plusDays(3);
        enrollment.setEnrollmentDate(later);
        assertEquals(later, enrollment.getEnrollmentDate());
    }
}


