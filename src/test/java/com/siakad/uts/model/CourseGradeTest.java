package com.siakad.uts.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit Test untuk class CourseGrade
 */

public class CourseGradeTest {
    private CourseGrade grade;

    @BeforeEach
    void setUp() {
        grade = new CourseGrade("IF101", 3, 4.0);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("IF101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testSetters() {
        grade.setCourseCode("IF202");
        grade.setCredits(4);
        grade.setGradePoint(3.5);

        assertEquals("IF202", grade.getCourseCode());
        assertEquals(4, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint());
    }

    @Test
    void testDefaultConstructor() {
        CourseGrade emptyGrade = new CourseGrade();
        assertNull(emptyGrade.getCourseCode());
        assertEquals(0, emptyGrade.getCredits());
        assertEquals(0.0, emptyGrade.getGradePoint());
    }

    @Test
    void testValidGradePointRange() {
        grade.setGradePoint(0.0);
        assertEquals(0.0, grade.getGradePoint());

        grade.setGradePoint(4.0);
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testInvalidGradePoint() {
        grade.setGradePoint(-1.0);
        assertEquals(-1.0, grade.getGradePoint(),
                "Nilai gradePoint tidak tervalidasi dalam class, masih bisa bernilai negatif");

        grade.setGradePoint(5.0);
        assertEquals(5.0, grade.getGradePoint(),
                "Nilai gradePoint di atas 4.0 juga tidak tervalidasi, ini hanya untuk pengujian awareness");

    }
}
