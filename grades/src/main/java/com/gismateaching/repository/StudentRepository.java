package com.gismateaching.repository;

import com.gismateaching.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    boolean existsByStudentNumber(String studentNumber);
    Optional<Student> findByStudentNumber(String studentNumber);
    List<Student> findByProgrammeIgnoreCase(String programme);
}
