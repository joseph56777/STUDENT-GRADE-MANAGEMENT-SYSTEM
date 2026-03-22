package com.gismateaching.controller;

import com.gismateaching.dto.DTOs;
import com.gismateaching.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<DTOs.EnrollmentResponse> enroll(
            @Valid @RequestBody DTOs.EnrollRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.enrollStudent(req));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<DTOs.EnrollmentResponse>> getByStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByStudent(studentId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<DTOs.EnrollmentResponse>> getByCourse(
            @PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourse(courseId));
    }

    @PatchMapping("/{id}/grade")
    public ResponseEntity<DTOs.EnrollmentResponse> submitGrade(
            @PathVariable Long id, @Valid @RequestBody DTOs.GradeRequest req) {
        return ResponseEntity.ok(enrollmentService.submitGrade(id, req.grade));
    }

    @GetMapping("/student/{studentId}/summary")
    public ResponseEntity<DTOs.StudentSummary> getStudentSummary(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getStudentSummary(studentId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id) {
        enrollmentService.removeEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}
