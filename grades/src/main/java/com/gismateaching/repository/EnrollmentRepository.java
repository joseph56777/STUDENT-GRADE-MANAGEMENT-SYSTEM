package com.gismateaching.repository;

import com.gismateaching.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT e FROM Enrollment e WHERE e.student.id = :studentId AND e.grade IS NOT NULL")
    List<Enrollment> findGradedEnrollmentsByStudent(@Param("studentId") Long studentId);

    @Query("SELECT AVG(e.grade) FROM Enrollment e WHERE e.student.id = :studentId AND e.grade IS NOT NULL")
    Double findAverageGradeByStudent(@Param("studentId") Long studentId);
}
