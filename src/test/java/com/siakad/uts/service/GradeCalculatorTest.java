package com.siakad.uts.service;

import com.siakad.uts.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit Test untuk class GradeCalculator
 * Pengujian murni tanpa mock/stub
 */
public class GradeCalculatorTest {
    private GradeCalculator gradeCalculator;

    @BeforeEach
    void setup() {
        gradeCalculator = new GradeCalculator();
    }

    // =====================================
    // TEST UNTUK calculateGPA()
    // =====================================
    @Test
    @DisplayName("✅ calculateGPA() - Hitung IPK dengan data valid")
    void testCalculateGPA_Valid() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("IF101", 3, 4.0), // A
                new CourseGrade("IF102", 3, 3.0), // B
                new CourseGrade("IF103", 2, 2.0)  // C
        );

        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(3.13, gpa, 0.01);
    }

    @Test
    @DisplayName("✅ calculateGPA() - Data kosong menghasilkan 0.0")
    void testCalculateGPA_EmptyList() {
        double gpa = gradeCalculator.calculateGPA(Collections.emptyList());
        assertEquals(0.0, gpa);
    }

    @Test
    @DisplayName("❌ calculateGPA() - Grade point tidak valid (<0 atau >4)")
    void testCalculateGPA_InvalidGradePoint() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("IF101", 3, 4.5)
        );
        assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    @DisplayName("✅ calculateGPA() - Semua SKS = 0 menghasilkan 0.0")
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("IF101", 0, 4.0),
                new CourseGrade("IF102", 0, 3.0)
        );
        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(0.0, gpa);
    }

    @Test
    @DisplayName("✅ calculateGPA() - Data null menghasilkan 0.0")
    void testCalculateGPA_NullList() {
        double gpa = gradeCalculator.calculateGPA(null);
        assertEquals(0.0, gpa);
    }

    // =====================================
    // TEST UNTUK determineAcademicStatus()
    // =====================================
    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 1-2, IPK >= 2.0 → ACTIVE")
    void testDetermineAcademicStatus_Semester1_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 1-2, IPK < 2.0 → PROBATION")
    void testDetermineAcademicStatus_Semester1_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.9, 2));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 3-4, IPK >= 2.25 → ACTIVE")
    void testDetermineAcademicStatus_Semester3_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 3));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 3-4, IPK 2.0–2.24 → PROBATION")
    void testDetermineAcademicStatus_Semester3_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 4));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 3-4, IPK < 2.0 → SUSPENDED")
    void testDetermineAcademicStatus_Semester3_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 3));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 5+, IPK >= 2.5 → ACTIVE")
    void testDetermineAcademicStatus_Semester5_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(3.2, 6));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 5+, IPK 2.0–2.49 → PROBATION")
    void testDetermineAcademicStatus_Semester5_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.3, 5));
    }

    @Test
    @DisplayName("✅ determineAcademicStatus() - Semester 5+, IPK < 2.0 → SUSPENDED")
    void testDetermineAcademicStatus_Semester5_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.5, 7));
    }

    @Test
    @DisplayName("❌ determineAcademicStatus() - GPA di luar rentang (negatif)")
    void testDetermineAcademicStatus_InvalidGPA() {
        assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(-1.0, 3));
    }

    @Test
    @DisplayName("❌ determineAcademicStatus() - Semester negatif")
    void testDetermineAcademicStatus_InvalidSemester() {
        assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    // =====================================
    // TEST UNTUK calculateMaxCredits()
    // =====================================
    @Test
    @DisplayName("✅ calculateMaxCredits() - IPK >= 3.0 → 24 SKS")
    void testCalculateMaxCredits_HighGPA() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.5));
    }

    @Test
    @DisplayName("✅ calculateMaxCredits() - IPK 2.5–2.99 → 21 SKS")
    void testCalculateMaxCredits_MidHighGPA() {
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.7));
    }

    @Test
    @DisplayName("✅ calculateMaxCredits() - IPK 2.0–2.49 → 18 SKS")
    void testCalculateMaxCredits_MidLowGPA() {
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.3));
    }

    @Test
    @DisplayName("✅ calculateMaxCredits() - IPK < 2.0 → 15 SKS")
    void testCalculateMaxCredits_LowGPA() {
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.5));
    }

    @Test
    @DisplayName("❌ calculateMaxCredits() - GPA di luar rentang valid")
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateMaxCredits(4.5));
    }
}

