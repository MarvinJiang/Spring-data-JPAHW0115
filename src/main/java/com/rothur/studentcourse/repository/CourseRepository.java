package com.rothur.studentcourse.repository;

import com.rothur.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Course entity
 * 
 * Extends JpaRepository which provides standard CRUD operations
 * and custom query methods using Spring Data JPA conventions
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /**
     * Find course by course code
     */
    Optional<Course> findByCourseCode(String courseCode);

    /**
     * Find courses by name (case-insensitive partial match)
     */
    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    /**
     * Find courses by instructor name
     */
    List<Course> findByInstructorNameContainingIgnoreCase(String instructorName);

    /**
     * Find courses by credits
     */
    List<Course> findByCredits(Integer credits);

    /**
     * Find all courses a specific student is enrolled in
     */
    @Query("SELECT c FROM Course c JOIN c.students s WHERE s.id = :studentId")
    List<Course> findCoursesByStudentId(@Param("studentId") Long studentId);

    /**
     * Find all courses with their students eagerly loaded
     */
    @Query("SELECT DISTINCT c FROM Course c LEFT JOIN FETCH c.students")
    List<Course> findAllWithStudents();

    /**
     * Find course by id with students eagerly loaded
     */
    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.students WHERE c.id = :id")
    Optional<Course> findByIdWithStudents(@Param("id") Long id);

    /**
     * Check if course code already exists
     */
    boolean existsByCourseCode(String courseCode);

    /**
     * Count students enrolled in a course
     */
    @Query("SELECT COUNT(s) FROM Course c JOIN c.students s WHERE c.id = :courseId")
    Long countStudentsByCourseId(@Param("courseId") Long courseId);
}
