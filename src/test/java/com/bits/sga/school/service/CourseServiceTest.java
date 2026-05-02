package com.bits.sga.school.service;

import com.bits.sga.school.entity.Course;
import com.bits.sga.school.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void create_savesCourse() {
        Course incoming = sampleCourseWithoutId();

        when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Course saved = courseService.create(incoming);
        assertThat(saved.getCode()).isEqualTo("SRV101");

        verify(courseRepository).save(incoming);
    }

    @Test
    void findAll_readsFromRepository() {
        Course c = sampleCourseWithoutId();
        when(courseRepository.findAll()).thenReturn(List.of(c));

        assertThat(courseService.findAll()).containsExactly(c);

        verify(courseRepository).findAll();
    }

    @Test
    void update_appliesRequestedFields_whenCourseExists() {
        Course persisted = sampleCourseWithoutId();
        persisted.setId(7L);

        when(courseRepository.findById(7L)).thenReturn(Optional.of(persisted));
        when(courseRepository.save(persisted)).thenReturn(persisted);

        Course updated = courseService.update(7L, "SRV202", "Service layer lab", 4);

        assertThat(updated.getCode()).isEqualTo("SRV202");
        assertThat(updated.getCredits()).isEqualTo(4);
        verify(courseRepository).save(persisted);
    }

    @Test
    void update_throws_whenMissingCourse() {
        when(courseRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.update(1L, "X", "Missing", 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    private static Course sampleCourseWithoutId() {
        Course course = new Course();
        course.setCode("SRV101");
        course.setTitle("Original title");
        course.setCredits(3);
        return course;
    }
}
