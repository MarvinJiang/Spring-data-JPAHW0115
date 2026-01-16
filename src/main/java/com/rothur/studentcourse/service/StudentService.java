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
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    /**
     * Get all students
     */
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Get all students with their courses
     */
    @Transactional(readOnly = true)
    public List<Student> getAllStudentsWithCourses() {
        return studentRepository.findAllWithCourses();
    }

    /**
     * Get student by ID
     */
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));
    }

    /**
     * Get student by ID with courses
     */
    @Transactional(readOnly = true)
    public Student getStudentByIdWithCourses(Long id) {
        return studentRepository.findByIdWithCourses(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));
    }

    /**
     * Create a new student
     */
    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        if (student.getStudentNumber() != null &&
                studentRepository.existsByStudentNumber(student.getStudentNumber())) {
            throw new IllegalArgumentException("Sltudent number aready exists: " + student.getStudentNumber());
        }
        return studentRepository.save(student);
    }

    /**
     * Update an existing student
     */
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);

        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setEmail(studentDetails.getEmail());
        student.setStudentNumber(studentDetails.getStudentNumber());

        return studentRepository.save(student);
    }

    /**
     * Delete a student
     */
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        // Remove student from all courses before deleting
        for (Course course : student.getCourses()) {
            course.getStudents().remove(student);
        }
        studentRepository.delete(student);
    }

    /**
     * Enroll a student in a course
     */
    public Student enrollInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findByIdWithCourses(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + courseId));

        student.enrollInCourse(course);
        return studentRepository.save(student);
    }

    /**
     * Drop a course for a student
     */
    public Student dropCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findByIdWithCourses(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + courseId));

        student.dropCourse(course);
        return studentRepository.save(student);
    }

    /**
     * Get all courses for a student
     */
    @Transactional(readOnly = true)
    public List<Course> getStudentCourses(Long studentId) {
        return courseRepository.findCoursesByStudentId(studentId);
    }

    /**
     * Search students by last name
     */
    @Transactional(readOnly = true)
    public List<Student> searchByLastName(String lastName) {
        return studentRepository.findByLastNameContainingIgnoreCase(lastName);
    }
}
