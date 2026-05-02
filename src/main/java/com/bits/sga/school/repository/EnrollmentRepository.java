package com.bits.sga.school.repository;

import com.bits.sga.school.dto.StudentCourseRow;
import com.bits.sga.school.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    /** INNER JOIN Enrollment with Student and Course (JOIN is inner join in JPQL). */
    @Query(
            """
                    SELECT new com.bits.sga.school.dto.StudentCourseRow(
                        s.id, s.name, s.email,
                        c.id, c.code, c.title, c.credits,
                        e.grade)
                    FROM Enrollment e
                    JOIN e.student s
                    JOIN e.course c
                    ORDER BY s.name ASC, c.code ASC
                    """)
    List<StudentCourseRow> findAllStudentCoursesInnerJoin();
}
