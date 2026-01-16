package com.rothur.studentcourse.repository;

import com.rothur.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Student entity
 * 
 * Extends JpaRepository which provides standard CRUD operations
 * and custom query methods using Spring Data JPA conventions
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find student by email
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find student by student number
     */
    Optional<Student> findByStudentNumber(String studentNumber);

    /**
     * Find students by last name (case-insensitive)
     */
    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    /**
     * Find all students enrolled in a specific course
     */
    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.id = :courseId")
    List<Student> findStudentsByCourseId(@Param("courseId") Long courseId);

    /**
     * Find all students with their courses eagerly loaded
     */
    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.courses")
    List<Student> findAllWithCourses();

    /**
     * Find student by id with courses eagerly loaded
     */
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.courses WHERE s.id = :id")
    Optional<Student> findByIdWithCourses(@Param("id") Long id);

    /**
     * Check if email already exists
     */
    boolean existsByEmail(String email);

    /**
     * Check if student number already exists
     */
    boolean existsByStudentNumber(String studentNumber);
}
