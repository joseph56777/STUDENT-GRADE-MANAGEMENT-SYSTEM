package com.gismateaching.service;

import com.gismateaching.dto.DTOs;
import com.gismateaching.exception.BadRequestException;
import com.gismateaching.exception.ResourceNotFoundException;
import com.gismateaching.model.Enrollment;
import com.gismateaching.model.Student;
import com.gismateaching.model.Course;
import com.gismateaching.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public DTOs.EnrollmentResponse enrollStudent(DTOs.EnrollRequest req) {
        Student student = studentService.findOrThrow(req.studentId);
        Course course = courseService.findOrThrow(req.courseId);

        if (enrollmentRepository.existsByStudentIdAndCourseId(req.studentId, req.courseId)) {
            throw new BadRequestException(
                student.getFullName() + " is already enrolled in " + course.getTitle() + ".");
        }

        Enrollment enrollment = new Enrollment(student, course);
        return toResponse(enrollmentRepository.save(enrollment));
    }

    @Transactional(readOnly = true)
    public List<DTOs.EnrollmentResponse> getEnrollmentsByStudent(Long studentId) {
        studentService.findOrThrow(studentId);
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DTOs.EnrollmentResponse> getEnrollmentsByCourse(Long courseId) {
        courseService.findOrThrow(courseId);
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DTOs.EnrollmentResponse submitGrade(Long enrollmentId, Double grade) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", enrollmentId));
        enrollment.setGrade(grade);
        return toResponse(enrollmentRepository.save(enrollment));
    }

    public DTOs.StudentSummary getStudentSummary(Long studentId) {
        Student student = studentService.findOrThrow(studentId);
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        List<Enrollment> graded = enrollmentRepository.findGradedEnrollmentsByStudent(studentId);
        Double avg = enrollmentRepository.findAverageGradeByStudent(studentId);

        DTOs.StudentSummary summary = new DTOs.StudentSummary();
        summary.studentId = student.getId();
        summary.fullName = student.getFullName();
        summary.programme = student.getProgramme();
        summary.totalCourses = enrollments.size();
        summary.averageGrade = avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
        summary.passedCourses = (int) graded.stream().filter(Enrollment::isPassing).count();
        summary.failedCourses = (int) graded.stream().filter(e -> !e.isPassing()).count();
        return summary;
    }

    public void removeEnrollment(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", enrollmentId));
        enrollmentRepository.delete(enrollment);
    }

    private DTOs.EnrollmentResponse toResponse(Enrollment e) {
        DTOs.EnrollmentResponse r = new DTOs.EnrollmentResponse();
        r.id = e.getId();
        r.studentId = e.getStudent().getId();
        r.studentName = e.getStudent().getFullName();
        r.studentNumber = e.getStudent().getStudentNumber();
        r.courseId = e.getCourse().getId();
        r.courseCode = e.getCourse().getCourseCode();
        r.courseTitle = e.getCourse().getTitle();
        r.grade = e.getGrade();
        r.letterGrade = e.getLetterGrade();
        r.passing = e.isPassing();
        r.enrolledOn = e.getEnrolledOn();
        return r;
    }
}
