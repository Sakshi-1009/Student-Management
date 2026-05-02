package com.bits.sga.school.service;

import com.bits.sga.school.entity.Student;
import com.bits.sga.school.repository.StudentRepository;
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
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void create_savesStudent() {
        Student incoming = sampleStudentWithoutId();

        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student saved = studentService.create(incoming);
        assertThat(saved.getEmail()).isEqualTo("unit@school.edu");

        verify(studentRepository).save(incoming);
    }

    @Test
    void findAll_readsFromRepository() {
        Student s = sampleStudentWithoutId();
        when(studentRepository.findAll()).thenReturn(List.of(s));

        assertThat(studentService.findAll()).containsExactly(s);

        verify(studentRepository).findAll();
    }

    @Test
    void update_appliesRequestedFields_whenStudentExists() {
        Student persisted = sampleStudentWithoutId();
        persisted.setId(42L);

        when(studentRepository.findById(42L)).thenReturn(Optional.of(persisted));
        when(studentRepository.save(persisted)).thenReturn(persisted);

        Student result = studentService.update(42L, "Renamed Student", "renamed@school.edu", "CS");

        assertThat(result.getName()).isEqualTo("Renamed Student");
        assertThat(result.getEmail()).isEqualTo("renamed@school.edu");
        assertThat(result.getMajor()).isEqualTo("CS");
        verify(studentRepository).save(persisted);
    }

    @Test
    void update_throws_whenMissingStudent() {
        when(studentRepository.findById(9L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.update(9L, "N", "e@school.edu", "X"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    private static Student sampleStudentWithoutId() {
        Student student = new Student();
        student.setName("Original Student");
        student.setEmail("unit@school.edu");
        student.setMajor("Economics");
        return student;
    }
}
