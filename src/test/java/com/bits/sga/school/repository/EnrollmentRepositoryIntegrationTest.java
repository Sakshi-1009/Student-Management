package com.bits.sga.school.repository;

import com.bits.sga.school.dto.StudentCourseRow;
import com.bits.sga.school.entity.Course;
import com.bits.sga.school.entity.Enrollment;
import com.bits.sga.school.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EnrollmentRepositoryIntegrationTest {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findAllStudentCoursesInnerJoin_returnsJoinedRows() {
        Student student = new Student();
        student.setName("Repository Student");
        student.setEmail("repo.student@school.edu");
        student.setMajor("Electronics");

        Course course = new Course();
        course.setCode("REPO101");
        course.setTitle("Repository internals");
        course.setCredits(2);

        entityManager.persist(student);
        entityManager.persist(course);
        entityManager.flush();

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade("B+");

        enrollmentRepository.save(enrollment);
        enrollmentRepository.flush();

        List<StudentCourseRow> rows = enrollmentRepository.findAllStudentCoursesInnerJoin();

        assertThat(rows.stream().filter(r -> "REPO101".equals(r.getCourseCode())))
                .anySatisfy(
                        row -> {
                            assertThat(row.getStudentEmail()).isEqualTo("repo.student@school.edu");
                            assertThat(row.getCourseTitle()).isEqualTo("Repository internals");
                            assertThat(row.getCredits()).isEqualTo(2);
                            assertThat(row.getGrade()).isEqualTo("B+");
                        });
    }
}
