package com.gismateaching.service;

import com.gismateaching.dto.DTOs;
import com.gismateaching.exception.BadRequestException;
import com.gismateaching.exception.ResourceNotFoundException;
import com.gismateaching.model.Student;
import com.gismateaching.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public DTOs.StudentResponse createStudent(DTOs.StudentRequest req) {
        if (studentRepository.existsByEmail(req.email)) {
            throw new BadRequestException("A student with email '" + req.email + "' already exists.");
        }
        if (studentRepository.existsByStudentNumber(req.studentNumber)) {
            throw new BadRequestException("Student number '" + req.studentNumber + "' is already taken.");
        }
        Student student = new Student(req.firstName, req.lastName, req.email,
                req.studentNumber, req.dateOfBirth, req.programme);
        return toResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<DTOs.StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DTOs.StudentResponse getStudentById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<DTOs.StudentResponse> getStudentsByProgramme(String programme) {
        return studentRepository.findByProgrammeIgnoreCase(programme).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DTOs.StudentResponse updateStudent(Long id, DTOs.StudentRequest req) {
        Student student = findOrThrow(id);
        if (!student.getEmail().equals(req.email) && studentRepository.existsByEmail(req.email)) {
            throw new BadRequestException("Email '" + req.email + "' is already in use.");
        }
        if (!student.getStudentNumber().equals(req.studentNumber)
                && studentRepository.existsByStudentNumber(req.studentNumber)) {
            throw new BadRequestException("Student number '" + req.studentNumber + "' is already taken.");
        }
        student.setFirstName(req.firstName);
        student.setLastName(req.lastName);
        student.setEmail(req.email);
        student.setStudentNumber(req.studentNumber);
        student.setDateOfBirth(req.dateOfBirth);
        student.setProgramme(req.programme);
        return toResponse(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        studentRepository.delete(findOrThrow(id));
    }

    Student findOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    DTOs.StudentResponse toResponse(Student s) {
        DTOs.StudentResponse r = new DTOs.StudentResponse();
        r.id = s.getId();
        r.fullName = s.getFullName();
        r.firstName = s.getFirstName();
        r.lastName = s.getLastName();
        r.email = s.getEmail();
        r.studentNumber = s.getStudentNumber();
        r.dateOfBirth = s.getDateOfBirth();
        r.programme = s.getProgramme();
        r.enrolledAt = s.getEnrolledAt();
        return r;
    }
}
