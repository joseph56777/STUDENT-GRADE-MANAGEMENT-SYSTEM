package com.gismateaching.controller;

import com.gismateaching.dto.DTOs;
import com.gismateaching.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<DTOs.CourseResponse> create(@Valid @RequestBody DTOs.CourseRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.createCourse(req));
    }

    @GetMapping
    public ResponseEntity<List<DTOs.CourseResponse>> getAll(
            @RequestParam(required = false) String instructor) {
        if (instructor != null) {
            return ResponseEntity.ok(courseService.getCoursesByInstructor(instructor));
        }
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DTOs.CourseResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DTOs.CourseResponse> update(
            @PathVariable Long id, @Valid @RequestBody DTOs.CourseRequest req) {
        return ResponseEntity.ok(courseService.updateCourse(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
