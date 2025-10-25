package com.siakad.uts.service;

import com.siakad.uts.exception.*;
import com.siakad.uts.model.Course;
import com.siakad.uts.model.Enrollment;
import com.siakad.uts.model.Student;
import com.siakad.uts.repository.CourseRepository;
import com.siakad.uts.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * ✅ Unit Test Lengkap untuk EnrollmentService
 * Target: Instruction dan Branch Coverage 100%
 */
public class EnrollmentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private EnrollmentService enrollmentService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // ===========================================================
    // ✅ TEST: enrollCourse()
    // ===========================================================
    @Test
    @DisplayName("✅ enrollCourse() - Berhasil mendaftarkan mahasiswa ke mata kuliah")
    void testEnrollCourse_Success() {
        Student student = new Student("S001", "Wafa", "wafa@mail.com", 3.8, "ACTIVE");
        Course course = new Course("IF101", "Forensik Digital", 3, 40, 30, "Dr. Rina");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "IF101")).thenReturn(true);

        Enrollment result = enrollmentService.enrollCourse("S001", "IF101");

        assertNotNull(result);
        assertEquals("S001", result.getStudentId());
        assertEquals("IF101", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());
        verify(notificationService, times(1))
                .sendEmail(eq("wafa@mail.com"), anyString(), contains("Forensik Digital"));
    }

    @Test
    @DisplayName("❌ enrollCourse() - Mahasiswa tidak ditemukan")
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S404")).thenReturn(null);
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.enrollCourse("S404", "IF101"));
    }

    @Test
    @DisplayName("❌ enrollCourse() - Course tidak ditemukan")
    void testEnrollCourse_CourseNotFound() {
        Student s = new Student("S002", "Dina", "dina@mail.com", 3.0, "ACTIVE");
        when(studentRepository.findById("S002")).thenReturn(s);
        when(courseRepository.findByCourseCode("X404")).thenReturn(null);
        assertThrows(CourseNotFoundException.class,
                () -> enrollmentService.enrollCourse("S002", "X404"));
    }

    @Test
    @DisplayName("❌ enrollCourse() - Mahasiswa di-suspend")
    void testEnrollCourse_SuspendedStudent() {
        Student s = new Student("S003", "Reno", "reno@mail.com", 3.1, "SUSPENDED");
        when(studentRepository.findById("S003")).thenReturn(s);
        assertThrows(EnrollmentException.class,
                () -> enrollmentService.enrollCourse("S003", "IF101"));
    }

    @Test
    @DisplayName("❌ enrollCourse() - Kapasitas penuh")
    void testEnrollCourse_CourseFull() {
        Student s = new Student("S004", "Citra", "citra@mail.com", 3.4, "ACTIVE");
        Course c = new Course("IF102", "AI", 3, 30, 30, "Dr. Reni");
        when(studentRepository.findById("S004")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF102")).thenReturn(c);
        assertThrows(CourseFullException.class,
                () -> enrollmentService.enrollCourse("S004", "IF102"));
    }

    @Test
    @DisplayName("❌ enrollCourse() - Prasyarat tidak terpenuhi")
    void testEnrollCourse_PrerequisiteNotMet() {
        Student s = new Student("S005", "Lina", "lina@mail.com", 3.2, "ACTIVE");
        Course c = new Course("IF103", "ML", 3, 40, 20, "Dr. Tono");
        when(studentRepository.findById("S005")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF103")).thenReturn(c);
        when(courseRepository.isPrerequisiteMet("S005", "IF103")).thenReturn(false);
        assertThrows(PrerequisiteNotMetException.class,
                () -> enrollmentService.enrollCourse("S005", "IF103"));
    }

    @Test
    @DisplayName("✅ enrollCourse() - Edge Case: kapasitas tersisa 1")
    void testEnrollCourse_AtCapacityLimit() {
        Student s = new Student("S006", "Dinda", "dinda@mail.com", 3.7, "ACTIVE");
        Course c = new Course("IF104", "Pemrograman Web", 3, 30, 29, "Dr. Agus");
        when(studentRepository.findById("S006")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF104")).thenReturn(c);
        when(courseRepository.isPrerequisiteMet("S006", "IF104")).thenReturn(true);
        Enrollment result = enrollmentService.enrollCourse("S006", "IF104");
        assertEquals("APPROVED", result.getStatus());
    }

    // ===========================================================
    // ✅ TEST: validateCreditLimit()
    // ===========================================================
    @Test
    @DisplayName("✅ validateCreditLimit() - SKS dalam batas (TRUE)")
    void testValidateCreditLimit_Valid() {
        Student s = new Student("S007", "Lintang", "lintang@mail.com", 3.8, "ACTIVE");
        when(studentRepository.findById("S007")).thenReturn(s);
        when(gradeCalculator.calculateMaxCredits(3.8)).thenReturn(24);
        assertTrue(enrollmentService.validateCreditLimit("S007", 20));
    }

    @Test
    @DisplayName("✅ validateCreditLimit() - SKS sama dengan batas (TRUE)")
    void testValidateCreditLimit_EqualLimit() {
        Student s = new Student("S008", "Bima", "bima@mail.com", 3.0, "ACTIVE");
        when(studentRepository.findById("S008")).thenReturn(s);
        when(gradeCalculator.calculateMaxCredits(3.0)).thenReturn(20);
        assertTrue(enrollmentService.validateCreditLimit("S008", 20));
    }

    @Test
    @DisplayName("❌ validateCreditLimit() - SKS melebihi batas (FALSE)")
    void testValidateCreditLimit_Exceed() {
        Student s = new Student("S009", "Feri", "feri@mail.com", 2.0, "ACTIVE");
        when(studentRepository.findById("S009")).thenReturn(s);
        when(gradeCalculator.calculateMaxCredits(2.0)).thenReturn(18);
        assertFalse(enrollmentService.validateCreditLimit("S009", 22));
    }

    @Test
    @DisplayName("❌ validateCreditLimit() - Mahasiswa tidak ditemukan (Exception)")
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("X999")).thenReturn(null);
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.validateCreditLimit("X999", 10));
    }

    @Test
    @DisplayName("❌ validateCreditLimit() - Mahasiswa di-suspend (Exception)")
    void testValidateCreditLimit_Suspended() {
        Student s = new Student("S010", "Karin", "karin@mail.com", 3.4, "SUSPENDED");
        when(studentRepository.findById("S010")).thenReturn(s);
        assertThrows(EnrollmentException.class,
                () -> enrollmentService.validateCreditLimit("S010", 10));
    }

    // ===========================================================
    // ✅ TEST: dropCourse()
    // ===========================================================
    @Test
    @DisplayName("✅ dropCourse() - Berhasil drop mata kuliah")
    void testDropCourse_Success() {
        Student s = new Student("S011", "Gina", "gina@mail.com", 3.2, "ACTIVE");
        Course c = new Course("IF105", "Basis Data", 3, 40, 20, "Dr. Joko");
        when(studentRepository.findById("S011")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF105")).thenReturn(c);

        enrollmentService.dropCourse("S011", "IF105");

        verify(courseRepository, times(1)).update(any(Course.class));
        verify(notificationService, times(1))
                .sendEmail(eq("gina@mail.com"), anyString(), contains("Basis Data"));
    }

    @Test
    @DisplayName("❌ dropCourse() - Mahasiswa tidak ditemukan")
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("X010")).thenReturn(null);
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.dropCourse("X010", "IF105"));
    }

    @Test
    @DisplayName("❌ dropCourse() - Mata kuliah tidak ditemukan")
    void testDropCourse_CourseNotFound() {
        Student s = new Student("S012", "Putra", "putra@mail.com", 3.0, "ACTIVE");
        when(studentRepository.findById("S012")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF999")).thenReturn(null);
        assertThrows(CourseNotFoundException.class,
                () -> enrollmentService.dropCourse("S012", "IF999"));
    }

    @Test
    @DisplayName("✅ dropCourse() - Edge case: update null safe")
    void testDropCourse_NullAfterUpdate() {
        Student s = new Student("S013", "Alya", "alya@mail.com", 3.2, "ACTIVE");
        Course c = new Course("IF107", "Keamanan Jaringan", 3, 35, 10, "Dr. Luki");
        when(studentRepository.findById("S013")).thenReturn(s);
        when(courseRepository.findByCourseCode("IF107")).thenReturn(c);
        doAnswer(inv -> {
            Course arg = inv.getArgument(0);
            arg.setEnrolledCount(arg.getEnrolledCount() - 1);
            return null;
        }).when(courseRepository).update(any(Course.class));

        enrollmentService.dropCourse("S013", "IF107");

        verify(courseRepository, times(1)).update(any(Course.class));
        verify(notificationService, times(1))
                .sendEmail(eq("alya@mail.com"), anyString(), contains("Keamanan Jaringan"));
    }
}
