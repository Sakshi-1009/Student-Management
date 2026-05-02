package com.bits.sga.school.service;

import com.bits.sga.school.dto.StudentCourseRow;
import com.bits.sga.school.repository.EnrollmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EnrollmentQueryServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @InjectMocks
    private EnrollmentQueryService enrollmentQueryService;

    @Test
    void delegatesToRepositoryInnerJoinMethod() {
        List<StudentCourseRow> mocked =
                List.of(new StudentCourseRow(1L, "A", "a@school.edu", 2L, "C", "Course", 3, null));
        when(enrollmentRepository.findAllStudentCoursesInnerJoin()).thenReturn(mocked);

        assertThat(enrollmentQueryService.findAllJoinedRows()).isSameAs(mocked);

        verify(enrollmentRepository).findAllStudentCoursesInnerJoin();
    }
}
