package com.gismateaching.service;

import com.gismateaching.dto.DTOs;
import com.gismateaching.exception.BadRequestException;
import com.gismateaching.exception.ResourceNotFoundException;
import com.gismateaching.model.Course;
import com.gismateaching.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public DTOs.CourseResponse createCourse(DTOs.CourseRequest req) {
        if (courseRepository.existsByCourseCode(req.courseCode)) {
            throw new BadRequestException("Course code '" + req.courseCode + "' already exists.");
        }
        Course course = new Course(req.courseCode, req.title, req.description,
                req.credits, req.instructor);
        return toResponse(courseRepository.save(course));
    }

    @Transactional(readOnly = true)
    public List<DTOs.CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DTOs.CourseResponse getCourseById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<DTOs.CourseResponse> getCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructorIgnoreCase(instructor).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DTOs.CourseResponse updateCourse(Long id, DTOs.CourseRequest req) {
        Course course = findOrThrow(id);
        if (!course.getCourseCode().equals(req.courseCode)
                && courseRepository.existsByCourseCode(req.courseCode)) {
            throw new BadRequestException("Course code '" + req.courseCode + "' already exists.");
        }
        course.setCourseCode(req.courseCode);
        course.setTitle(req.title);
        course.setDescription(req.description);
        course.setCredits(req.credits);
        course.setInstructor(req.instructor);
        return toResponse(courseRepository.save(course));
    }

    public void deleteCourse(Long id) {
        courseRepository.delete(findOrThrow(id));
    }

    Course findOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }

    DTOs.CourseResponse toResponse(Course c) {
        DTOs.CourseResponse r = new DTOs.CourseResponse();
        r.id = c.getId();
        r.courseCode = c.getCourseCode();
        r.title = c.getTitle();
        r.description = c.getDescription();
        r.credits = c.getCredits();
        r.instructor = c.getInstructor();
        r.studentCount = c.getEnrollments().size();
        return r;
    }
}
