package com.rothur.studentcourse.service;

import com.rothur.studentcourse.entity.Course;
import com.rothur.studentcourse.entity.Student;
import com.rothur.studentcourse.repository.CourseRepository;
import com.rothur.studentcourse.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    /**
     * Get all courses
     */
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Get all courses with their students
     */
    @Transactional(readOnly = true)
    public List<Course> getAllCoursesWithStudents() {
        return courseRepository.findAllWithStudents();
    }

    /**
     * Get course by ID
     */
    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));
    }

    /**
     * Get course by ID with students
     */
    @Transactional(readOnly = true)
    public Course getCourseByIdWithStudents(Long id) {
        return courseRepository.findByIdWithStudents(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));
    }

    /**
     * Create a new course
     */
    public Course createCourse(Course course) {
        if (courseRepository.existsByCourseCode(course.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists: " + course.getCourseCode());
        }
        return courseRepository.save(course);
    }

    /**
     * Update an existing course
     */
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = getCourseById(id);

        course.setCourseName(courseDetails.getCourseName());
        course.setCourseCode(courseDetails.getCourseCode());
        course.setDescription(courseDetails.getDescription());
        course.setCredits(courseDetails.getCredits());
        course.setInstructorName(courseDetails.getInstructorName());

        return courseRepository.save(course);
    }

    /**
     * Delete a course
     */
    public void deleteCourse(Long id) {
        Course course = courseRepository.findByIdWithStudents(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));

        // Remove course from all students before deleting
        for (Student student : course.getStudents()) {
            student.getCourses().remove(course);
        }
        courseRepository.delete(course);
    }

    /**
     * Get all students enrolled in a course
     */
    @Transactional(readOnly = true)
    public List<Student> getCourseStudents(Long courseId) {
        return studentRepository.findStudentsByCourseId(courseId);
    }

    /**
     * Search courses by name
     */
    @Transactional(readOnly = true)
    public List<Course> searchByName(String name) {
        return courseRepository.findByCourseNameContainingIgnoreCase(name);
    }

    /**
     * Find courses by instructor
     */
    @Transactional(readOnly = true)
    public List<Course> findByInstructor(String instructorName) {
        return courseRepository.findByInstructorNameContainingIgnoreCase(instructorName);
    }

    /**
     * Count students in a course
     */
    @Transactional(readOnly = true)
    public Long countStudentsInCourse(Long courseId) {
        return courseRepository.countStudentsByCourseId(courseId);
    }
}
