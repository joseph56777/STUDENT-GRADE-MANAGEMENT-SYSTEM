# Student Grade Management System
**M604 Advanced Programming — Gisma University of Applied Sciences**

A Spring Boot REST API for managing students, courses, enrollments and grades.

---

## How to Run

### Requirements
- Java 17+
- Maven (or use the built-in `mvnw`)

### Steps
1. Open the project in IntelliJ IDEA
2. Let Maven download dependencies automatically
3. Run `GradeManagementApplication.java`
4. API is live at `http://localhost:8080`

---

## API Endpoints

### Students `/api/students`
| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | List all students |
| GET | `/api/students?programme=MSc Computer Science` | Filter by programme |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Courses `/api/courses`
| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/courses` | Add a new course |
| GET | `/api/courses` | List all courses |
| GET | `/api/courses?instructor=Prof. Hameed` | Filter by instructor |
| GET | `/api/courses/{id}` | Get course by ID |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |

### Enrollments `/api/enrollments`
| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/enrollments` | Enroll a student in a course |
| GET | `/api/enrollments/student/{id}` | Get all courses for a student |
| GET | `/api/enrollments/course/{id}` | Get all students in a course |
| PATCH | `/api/enrollments/{id}/grade` | Submit a grade |
| GET | `/api/enrollments/student/{id}/summary` | Get student GPA summary |
| DELETE | `/api/enrollments/{id}` | Remove enrollment |

---

## Example Requests

**Add a student**
```json
POST /api/students
{
  "firstName": "Alice",
  "lastName": "Johnson",
  "email": "alice@gisma.com",
  "studentNumber": "STU001",
  "dateOfBirth": "2000-05-15",
  "programme": "MSc Computer Science"
}
```

**Add a course**
```json
POST /api/courses
{
  "courseCode": "M604",
  "title": "Advanced Programming",
  "description": "Java with Spring Boot",
  "credits": 5,
  "instructor": "Prof. Dr. Mazhar Hameed"
}
```

**Enroll student in a course**
```json
POST /api/enrollments
{
  "studentId": 1,
  "courseId": 1
}
```

**Submit a grade**
```json
PATCH /api/enrollments/1/grade
{
  "grade": 88.5
}
```

**Get student summary (GPA, pass/fail)**
```
GET /api/enrollments/student/1/summary
```

---

## H2 Database Console
Open in browser: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:gradedb`
- Username: `sa`
- Password: *(leave blank)*

---

## Project Structure
```
src/main/java/com/gismateaching/
├── GradeManagementApplication.java
├── DataSeeder.java
├── model/
│   ├── Student.java
│   ├── Course.java
│   └── Enrollment.java
├── dto/
│   └── DTOs.java
├── repository/
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   └── EnrollmentRepository.java
├── service/
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
├── controller/
│   ├── StudentController.java
│   ├── CourseController.java
│   └── EnrollmentController.java
└── exception/
    ├── ResourceNotFoundException.java
    ├── BadRequestException.java
    └── GlobalExceptionHandler.java
```
