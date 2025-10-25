package com.siakad.uts.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class Course
 */
public class CourseTest {
    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("IF101", "Pemrograman Dasar", 3, 40, 25, "Dr. Andi");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("IF101", course.getCourseCode());
        assertEquals("Forensik Digital", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Natasha Arum S.Kom, M.Kom", course.getLecturer());
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    void testSetters() {
        course.setCourseCode("IF202");
        course.setCourseName("Pengujian Perangkat Lunak");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(30);
        course.setLecturer("Natasha Arum S.Kom, M.Kom");

        assertEquals("IF202", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(30, course.getEnrolledCount());
        assertEquals("Dr. Budi", course.getLecturer());
    }

    @Test
    void testAddPrerequisite() {
        course.addPrerequisite("IF001");
        course.addPrerequisite("IF002");

        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("IF001"));
        assertTrue(course.getPrerequisites().contains("IF002"));
    }

    @Test
    void testSetPrerequisites() {
        course.setPrerequisites(Arrays.asList("IF111", "IF112"));

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("IF111", course.getPrerequisites().get(0));
        assertEquals("IF112", course.getPrerequisites().get(1));
    }

    @Test
    void testAddPrerequisiteWhenListIsNull() {
        course.setPrerequisites(null);
        course.addPrerequisite("IF099");

        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("IF099", course.getPrerequisites().get(0));
    }

    @Test
    void testDefaultConstructor() {
        Course emptyCourse = new Course();
        assertNotNull(emptyCourse.getPrerequisites());
        assertTrue(emptyCourse.getPrerequisites().isEmpty());
    }
}

