package com.rothur.studentcourse.controller;

import com.rothur.studentcourse.entity.Course;
import com.rothur.studentcourse.entity.Student;
import com.rothur.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Student operations
 */
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    /**
     * Get all students
     * GET /api/students
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /**
     * Get all students with their enrolled courses
     * GET /api/students/with-courses
     */
    @GetMapping("/with-courses")
    public ResponseEntity<List<Student>> getAllStudentsWithCourses() {
        return ResponseEntity.ok(studentService.getAllStudentsWithCourses());
    }

    /**
     * Get a student by ID
     * GET /api/students/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    /**
     * Get a student by ID with their enrolled courses
     * GET /api/students/{id}/with-courses
     */
    @GetMapping("/{id}/with-courses")
    public ResponseEntity<Student> getStudentByIdWithCourses(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentByIdWithCourses(id));
    }

    /**
     * Create a new student
     * POST /api/students
     */
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        Student created = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing student
     * PUT /api/students/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
            @Valid @RequestBody Student student) {
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    /**
     * Delete a student
     * DELETE /api/students/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Enroll a student in a course
     * POST /api/students/{studentId}/courses/{courseId}
     */
    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<Student> enrollInCourse(@PathVariable Long studentId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.enrollInCourse(studentId, courseId));
    }

    /**
     * Drop a course for a student
     * DELETE /api/students/{studentId}/courses/{courseId}
     */
    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<Student> dropCourse(@PathVariable Long studentId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.dropCourse(studentId, courseId));
    }

    /**
     * Get all courses for a student
     * GET /api/students/{id}/courses
     */
    @GetMapping("/{id}/courses")
    public ResponseEntity<List<Course>> getStudentCourses(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentCourses(id));
    }

    /**
     * Search students by last name
     * GET /api/students/search?lastName=xxx
     */
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam String lastName) {
        return ResponseEntity.ok(studentService.searchByLastName(lastName));
    }
}
