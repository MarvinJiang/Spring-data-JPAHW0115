package com.rothur.studentcourse.config;

import com.rothur.studentcourse.entity.Course;
import com.rothur.studentcourse.entity.Student;
import com.rothur.studentcourse.repository.CourseRepository;
import com.rothur.studentcourse.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Data initializer to populate sample data on application startup
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

        private final StudentRepository studentRepository;
        private final CourseRepository courseRepository;

        @Override
        @Transactional
        public void run(String... args) throws Exception {
                log.info("Initializing sample data...");

                // Create Courses
                Course java = Course.builder()
                                .courseName("Java Programming")
                                .courseCode("CS101")
                                .description("Introduction to Java programming language")
                                .credits(3)
                                .instructorName("Dr. James Gosling")
                                .build();

                Course spring = Course.builder()
                                .courseName("Spring Framework")
                                .courseCode("CS201")
                                .description("Learn Spring Boot and Spring Data JPA")
                                .credits(4)
                                .instructorName("Prof. Rod Johnson")
                                .build();

                Course database = Course.builder()
                                .courseName("Database Systems")
                                .courseCode("CS301")
                                .description("Relational databases and SQL")
                                .credits(3)
                                .instructorName("Dr. Edgar Codd")
                                .build();

                Course algorithms = Course.builder()
                                .courseName("Algorithms and Data Structures")
                                .courseCode("CS401")
                                .description("Fundamental algorithms and data structures")
                                .credits(4)
                                .instructorName("Prof. Donald Knuth")
                                .build();

                Course webDev = Course.builder()
                                .courseName("Web Development")
                                .courseCode("CS501")
                                .description("Full-stack web development")
                                .credits(3)
                                .instructorName("Dr. Tim Berners-Lee")
                                .build();

                // Save courses
                java = courseRepository.save(java);
                spring = courseRepository.save(spring);
                database = courseRepository.save(database);
                algorithms = courseRepository.save(algorithms);
                webDev = courseRepository.save(webDev);

                log.info("Created {} courses", courseRepository.count());

                // Create Students
                Student alice = Student.builder()
                                .firstName("Alice")
                                .lastName("Johnson")
                                .email("alice.johnson@example.com")
                                .studentNumber("STU001")
                                .build();

                Student bob = Student.builder()
                                .firstName("Bob")
                                .lastName("Smith")
                                .email("bob.smith@example.com")
                                .studentNumber("STU002")
                                .build();

                Student charlie = Student.builder()
                                .firstName("Charlie")
                                .lastName("Brown")
                                .email("charlie.brown@example.com")
                                .studentNumber("STU003")
                                .build();

                Student diana = Student.builder()
                                .firstName("Diana")
                                .lastName("Williams")
                                .email("diana.williams@example.com")
                                .studentNumber("STU004")
                                .build();

                Student eve = Student.builder()
                                .firstName("Eve")
                                .lastName("Davis")
                                .email("eve.davis@example.com")
                                .studentNumber("STU005")
                                .build();

                // Save students first
                alice = studentRepository.save(alice);
                bob = studentRepository.save(bob);
                charlie = studentRepository.save(charlie);
                diana = studentRepository.save(diana);
                eve = studentRepository.save(eve);

                log.info("Created {} students", studentRepository.count());

                // Enroll students in courses (Many-to-Many relationship)
                // Alice takes Java, Spring, and Database
                alice.enrollInCourse(java);
                alice.enrollInCourse(spring);
                alice.enrollInCourse(database);

                // Bob takes Java and Algorithms
                bob.enrollInCourse(java);
                bob.enrollInCourse(algorithms);

                // Charlie takes all courses
                charlie.enrollInCourse(java);
                charlie.enrollInCourse(spring);
                charlie.enrollInCourse(database);
                charlie.enrollInCourse(algorithms);
                charlie.enrollInCourse(webDev);

                // Diana takes Spring, Database, and Web Development
                diana.enrollInCourse(spring);
                diana.enrollInCourse(database);
                diana.enrollInCourse(webDev);

                // Eve takes Algorithms and Web Development
                eve.enrollInCourse(algorithms);
                eve.enrollInCourse(webDev);

                // Save students with their course enrollments
                studentRepository.save(alice);
                studentRepository.save(bob);
                studentRepository.save(charlie);
                studentRepository.save(diana);
                studentRepository.save(eve);

                log.info("Sample data initialization complete!");
                log.info("===========================================");
                log.info("Student-Course Enrollments:");
                log.info("- Alice: Java, Spring, Database");
                log.info("- Bob: Java, Algorithms");
                log.info("- Charlie: All 5 courses");
                log.info("- Diana: Spring, Database, Web Development");
                log.info("- Eve: Algorithms, Web Development");
                log.info("===========================================");
        }
}
