package com.bits.sga.school.service;

import com.bits.sga.school.repository.EnrollmentRepository;
import com.bits.sga.school.dto.StudentCourseRow;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EnrollmentQueryService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentQueryService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<StudentCourseRow> findAllJoinedRows() {
        return enrollmentRepository.findAllStudentCoursesInnerJoin();
    }
}
