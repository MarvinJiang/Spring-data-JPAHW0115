package com.rothur.studentcourse.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Course Entity
 * 
 * Represents a course in the system.
 * Has a Many-to-Many relationship with Student entity.
 */
@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Course name is required")
    @Column(name = "course_name", nullable = false)
    private String courseName;

    @NotBlank(message = "Course code is required")
    @Column(name = "course_code", unique = true, nullable = false)
    private String courseCode;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Positive(message = "Credits must be positive")
    @Column(nullable = false)
    private Integer credits;

    @Column(name = "instructor_name")
    private String instructorName;

    /**
     * Many-to-Many relationship with Student (inverse side)
     * 
     * - mappedBy: Indicates this is the inverse side of the relationship
     * - The "courses" refers to the field name in Student entity
     */
    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("courses")
    @Builder.Default
    private Set<Student> students = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Course course))
            return false;
        return id != null && id.equals(course.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", courseCode='" + courseCode + '\'' +
                ", credits=" + credits +
                ", instructorName='" + instructorName + '\'' +
                '}';
    }
}
