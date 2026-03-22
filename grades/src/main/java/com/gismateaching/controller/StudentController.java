package com.gismateaching.controller;

import com.gismateaching.dto.DTOs;
import com.gismateaching.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<DTOs.StudentResponse> create(@Valid @RequestBody DTOs.StudentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(req));
    }

    @GetMapping
    public ResponseEntity<List<DTOs.StudentResponse>> getAll(
            @RequestParam(required = false) String programme) {
        if (programme != null) {
            return ResponseEntity.ok(studentService.getStudentsByProgramme(programme));
        }
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DTOs.StudentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DTOs.StudentResponse> update(
            @PathVariable Long id, @Valid @RequestBody DTOs.StudentRequest req) {
        return ResponseEntity.ok(studentService.updateStudent(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
