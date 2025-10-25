package com.siakad.uts.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit Test untuk class Student
 */
public class StudentTest {
    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(
                "STU001",
                "Wafa Ulfiyah",
                "wafaulfiyah@gmail.com",
                "Cyber Security",
                5,
                3.50,
                "ACTIVE"
        );
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("STU001", student.getStudentId());
        assertEquals("Wafa Ulfiyah", student.getName());
        assertEquals("wafaulfiyah@gmail.com", student.getEmail());
        assertEquals("Cyber Security", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.50, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testSetters() {
        student.setStudentId("STU002");
        student.setName("Renata Putri");
        student.setEmail("renaa2@gmail.com");
        student.setMajor("Sistem Informasi");
        student.setSemester(6);
        student.setGpa(2.9);
        student.setAcademicStatus("PROBATION");

        assertEquals("STU002", student.getStudentId());
        assertEquals("Renata Putri", student.getName());
        assertEquals("renaa2@gmail.com", student.getEmail());
        assertEquals("Sistem Informasi", student.getMajor());
        assertEquals(6, student.getSemester());
        assertEquals(2.9, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }

    @Test
    void testDefaultConstructor() {
        Student empty = new Student("S002", "Andi", "andi@mail.com", 3.0, "SUSPENDED");

        assertNull(empty.getStudentId());
        assertNull(empty.getName());
        assertNull(empty.getEmail());
        assertNull(empty.getMajor());
        assertEquals(0, empty.getSemester());
        assertEquals(0.0, empty.getGpa());
        assertNull(empty.getAcademicStatus());
    }

    @Test
    void testGpaValueRange() {
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());

        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());

        student.setGpa(-1.0);
        assertEquals(-1.0, student.getGpa(),
                "GPA negatif masih bisa diatur, karena class belum punya validasi");

        student.setGpa(5.0);
        assertEquals(5.0, student.getGpa(),
                "GPA di atas 4.0 juga masih bisa diatur tanpa validasi");
    }

    @Test
    void testAcademicStatusValues() {
        student.setAcademicStatus("ACTIVE");
        assertEquals("ACTIVE", student.getAcademicStatus());

        student.setAcademicStatus("PROBATION");
        assertEquals("PROBATION", student.getAcademicStatus());

        student.setAcademicStatus("SUSPENDED");
        assertEquals("SUSPENDED", student.getAcademicStatus());
    }

    @Test
    void testEmailFormatAwareness() {
        student.setEmail("invalid-email");
        assertEquals("invalid-email", student.getEmail(),
                "Format email tidak tervalidasi dalam class (uji kesadaran potensi bug)");
    }
}


