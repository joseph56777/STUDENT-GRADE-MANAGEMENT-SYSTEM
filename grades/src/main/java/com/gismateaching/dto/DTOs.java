package com.gismateaching.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DTOs {

    // ── Student ───────────────────────────────────────────────────────────────

    public static class StudentRequest {
        @NotBlank(message = "First name is required")
        public String firstName;

        @NotBlank(message = "Last name is required")
        public String lastName;

        @Email(message = "Please enter a valid email")
        @NotBlank(message = "Email is required")
        public String email;

        @NotBlank(message = "Student number is required")
        public String studentNumber;

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        public LocalDate dateOfBirth;

        @NotBlank(message = "Programme is required")
        public String programme;
    }

    public static class StudentResponse {
        public Long id;
        public String fullName;
        public String firstName;
        public String lastName;
        public String email;
        public String studentNumber;
        public LocalDate dateOfBirth;
        public String programme;
        public LocalDateTime enrolledAt;
    }

    // ── Course ────────────────────────────────────────────────────────────────

    public static class CourseRequest {
        @NotBlank(message = "Course code is required")
        public String courseCode;

        @NotBlank(message = "Title is required")
        public String title;

        public String description;

        @Min(value = 1, message = "Credits must be at least 1")
        @Max(value = 30, message = "Credits cannot exceed 30")
        public int credits;

        @NotBlank(message = "Instructor name is required")
        public String instructor;
    }

    public static class CourseResponse {
        public Long id;
        public String courseCode;
        public String title;
        public String description;
        public int credits;
        public String instructor;
        public int studentCount;
    }

    // ── Enrollment ────────────────────────────────────────────────────────────

    public static class EnrollRequest {
        @NotNull(message = "Student ID is required")
        public Long studentId;

        @NotNull(message = "Course ID is required")
        public Long courseId;
    }

    public static class GradeRequest {
        @NotNull(message = "Grade is required")
        @DecimalMin(value = "0.0", message = "Grade cannot be below 0")
        @DecimalMax(value = "100.0", message = "Grade cannot exceed 100")
        public Double grade;
    }

    public static class EnrollmentResponse {
        public Long id;
        public Long studentId;
        public String studentName;
        public String studentNumber;
        public Long courseId;
        public String courseCode;
        public String courseTitle;
        public Double grade;
        public String letterGrade;
        public boolean passing;
        public LocalDate enrolledOn;
    }

    // ── Summary ───────────────────────────────────────────────────────────────

    public static class StudentSummary {
        public Long studentId;
        public String fullName;
        public String programme;
        public int totalCourses;
        public double averageGrade;
        public int passedCourses;
        public int failedCourses;
    }
}
