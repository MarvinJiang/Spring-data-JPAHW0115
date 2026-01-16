package com.rothur.studentcourse.controller;

import com.rothur.studentcourse.entity.Course;
import com.rothur.studentcourse.entity.Student;
import com.rothur.studentcourse.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Course operations
 */
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    /**
     * Get all courses
     * GET /api/courses
     */
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    /**
     * Get all courses with their enrolled students
     * GET /api/courses/with-students
     */
    @GetMapping("/with-students")
    public ResponseEntity<List<Course>> getAllCoursesWithStudents() {
        return ResponseEntity.ok(courseService.getAllCoursesWithStudents());
    }

    /**
     * Get a course by ID
     * GET /api/courses/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    /**
     * Get a course by ID with enrolled students
     * GET /api/courses/{id}/with-students
     */
    @GetMapping("/{id}/with-students")
    public ResponseEntity<Course> getCourseByIdWithStudents(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseByIdWithStudents(id));
    }

    /**
     * Create a new course
     * POST /api/courses
     */
    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course) {
        Course created = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing course
     * PUT /api/courses/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id,
            @Valid @RequestBody Course course) {
        return ResponseEntity.ok(courseService.updateCourse(id, course));
    }

    /**
     * Delete a course
     * DELETE /api/courses/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get all students enrolled in a course
     * GET /api/courses/{id}/students
     */
    @GetMapping("/{id}/students")
    public ResponseEntity<List<Student>> getCourseStudents(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseStudents(id));
    }

    /**
     * Get student count for a course
     * GET /api/courses/{id}/student-count
     */
    @GetMapping("/{id}/student-count")
    public ResponseEntity<Long> getStudentCount(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.countStudentsInCourse(id));
    }

    /**
     * Search courses by name
     * GET /api/courses/search?name=xxx
     */
    @GetMapping("/search")
    public ResponseEntity<List<Course>> searchCourses(@RequestParam String name) {
        return ResponseEntity.ok(courseService.searchByName(name));
    }

    /**
     * Find courses by instructor
     * GET /api/courses/by-instructor?instructor=xxx
     */
    @GetMapping("/by-instructor")
    public ResponseEntity<List<Course>> findByInstructor(@RequestParam String instructor) {
        return ResponseEntity.ok(courseService.findByInstructor(instructor));
    }
}
