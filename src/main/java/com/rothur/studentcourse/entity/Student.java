package com.rothur.studentcourse.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Student Entity
 * 
 * Represents a student in the system.
 * Has a Many-to-Many relationship with Course entity.
 */
@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "student_number", unique = true)
    private String studentNumber;

    /**
     * Many-to-Many relationship with Course
     * 
     * - @ManyToMany: Defines the many-to-many relationship
     * - @JoinTable: Specifies the join table that manages the relationship
     * - joinColumns: Defines the foreign key column for Student
     * - inverseJoinColumns: Defines the foreign key column for Course
     */
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "student_course", // Join table name
            joinColumns = @JoinColumn(name = "student_id"), // FK to Student
            inverseJoinColumns = @JoinColumn(name = "course_id") // FK to Course
    )
    @JsonIgnoreProperties("students")
    @Builder.Default
    private Set<Course> courses = new HashSet<>();

    // Helper methods for managing the bidirectional relationship

    /**
     * Enroll student in a course
     */
    public void enrollInCourse(Course course) {
        this.courses.add(course);
        course.getStudents().add(this);
    }

    /**
     * Drop a course
     */
    public void dropCourse(Course course) {
        this.courses.remove(course);
        course.getStudents().remove(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Student student))
            return false;
        return id != null && id.equals(student.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", studentNumber='" + studentNumber + '\'' +
                '}';
    }
}
