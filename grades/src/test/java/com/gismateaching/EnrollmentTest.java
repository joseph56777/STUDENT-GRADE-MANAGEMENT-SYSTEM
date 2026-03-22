package com.gismateaching;

import com.gismateaching.exception.BadRequestException;
import com.gismateaching.model.Course;
import com.gismateaching.model.Enrollment;
import com.gismateaching.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    private Student student;
    private Course course;
    private Enrollment enrollment;

    @BeforeEach
    void setUp() {
        student = new Student("Alice", "Johnson", "alice@gisma.com",
                "STU001", LocalDate.of(2000, 3, 15), "MSc Computer Science");

        course = new Course("M608", "Advanced Programming",
                "Java with Spring Boot", 10, "Prof. Joseph");

        enrollment = new Enrollment(student, course);
    }

    @Test
    @DisplayName("Letter grade should be A for score 90 and above")
    void letterGrade_ninetyAndAbove_returnsA() {
        enrollment.setGrade(95.0);
        assertEquals("A", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Letter grade should be B for score between 80 and 89")
    void letterGrade_eightyRange_returnsB() {
        enrollment.setGrade(85.0);
        assertEquals("B", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Letter grade should be C for score between 70 and 79")
    void letterGrade_seventyRange_returnsC() {
        enrollment.setGrade(72.0);
        assertEquals("C", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Letter grade should be D for score between 60 and 69")
    void letterGrade_sixtyRange_returnsD() {
        enrollment.setGrade(65.0);
        assertEquals("D", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Letter grade should be F for score below 60")
    void letterGrade_belowSixty_returnsF() {
        enrollment.setGrade(45.0);
        assertEquals("F", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Should return N/A when no grade has been set")
    void letterGrade_noGrade_returnsNA() {
        assertEquals("N/A", enrollment.getLetterGrade());
    }

    @Test
    @DisplayName("Student should be passing when grade is 60 or above")
    void isPassing_gradeAboveSixty_returnsTrue() {
        enrollment.setGrade(60.0);
        assertTrue(enrollment.isPassing());
    }

    @Test
    @DisplayName("Student should be failing when grade is below 60")
    void isPassing_gradeBelow60_returnsFalse() {
        enrollment.setGrade(59.9);
        assertFalse(enrollment.isPassing());
    }

    @Test
    @DisplayName("Student should not be passing when no grade is submitted yet")
    void isPassing_noGrade_returnsFalse() {
        assertFalse(enrollment.isPassing());
    }

    @Test
    @DisplayName("getFullName should combine first and last name correctly")
    void getFullName_returnsCorrectFormat() {
        assertEquals("Alice Johnson", student.getFullName());
    }
}
