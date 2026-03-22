package com.gismateaching;

import com.gismateaching.model.Course;
import com.gismateaching.model.Enrollment;
import com.gismateaching.model.Student;
import com.gismateaching.repository.CourseRepository;
import com.gismateaching.repository.EnrollmentRepository;
import com.gismateaching.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public DataSeeder(StudentRepository studentRepository,
                      CourseRepository courseRepository,
                      EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public void run(String... args) {

        // ── Students ──────────────────────────────────────────────────────────
        Student alice = studentRepository.save(new Student(
                "Alice", "Johnson", "alice@gisma.com",
                "STU001", LocalDate.of(2000, 3, 15),
                "MSc Computer Science"));

        Student bob = studentRepository.save(new Student(
                "Bob", "Smith", "bob@gisma.com",
                "STU002", LocalDate.of(1999, 7, 22),
                "MSc Computer Science"));

        Student carol = studentRepository.save(new Student(
                "Carol", "White", "carol@gisma.com",
                "STU003", LocalDate.of(2001, 11, 5),
                "MSc Data Science"));

        Student david = studentRepository.save(new Student(
                "David", "Brown", "david@gisma.com",
                "STU004", LocalDate.of(2000, 1, 30),
                "MSc Data Science"));

        // ── Courses ───────────────────────────────────────────────────────────
        Course java = courseRepository.save(new Course(
                "M604",
                "Advanced Programming",
                "Advanced Java programming with Spring Boot",
                10,
                "Prof. Dr. Joseph Antony"));

        Course ml = courseRepository.save(new Course(
                "M605",
                "Machine Learning",
                "Introduction to ML algorithms and applications",
                5,
                "Prof. Dr. Sarah Khan"));

        Course db = courseRepository.save(new Course(
                "M606",
                "Database Systems",
                "Relational and NoSQL database design",
                5,
                "Prof. Dr. Mazhar Hameed"));

        Course stats = courseRepository.save(new Course(
                "M607",
                "Statistics for Data Science",
                "Statistical methods and probability theory",
                5,
                "Prof. Dr. Sarah Khan"));

        // ── Enrollments with grades ───────────────────────────────────────────
        Enrollment e1 = enrollmentRepository.save(new Enrollment(alice, java));
        e1.setGrade(88.0);
        enrollmentRepository.save(e1);

        Enrollment e2 = enrollmentRepository.save(new Enrollment(alice, ml));
        e2.setGrade(76.5);
        enrollmentRepository.save(e2);

        Enrollment e3 = enrollmentRepository.save(new Enrollment(alice, db));
        e3.setGrade(91.0);
        enrollmentRepository.save(e3);

        Enrollment e4 = enrollmentRepository.save(new Enrollment(bob, java));
        e4.setGrade(55.0);
        enrollmentRepository.save(e4);

        Enrollment e5 = enrollmentRepository.save(new Enrollment(bob, db));
        e5.setGrade(72.0);
        enrollmentRepository.save(e5);

        // Bob enrolled in ML but no grade yet
        enrollmentRepository.save(new Enrollment(bob, ml));

        Enrollment e7 = enrollmentRepository.save(new Enrollment(carol, ml));
        e7.setGrade(95.0);
        enrollmentRepository.save(e7);

        Enrollment e8 = enrollmentRepository.save(new Enrollment(carol, stats));
        e8.setGrade(89.0);
        enrollmentRepository.save(e8);

        Enrollment e9 = enrollmentRepository.save(new Enrollment(david, stats));
        e9.setGrade(63.0);
        enrollmentRepository.save(e9);

        Enrollment e10 = enrollmentRepository.save(new Enrollment(david, ml));
        e10.setGrade(48.0);
        enrollmentRepository.save(e10);

        System.out.println("Sample data loaded: 4 students, 4 courses, 10 enrollments.");
    }
}
