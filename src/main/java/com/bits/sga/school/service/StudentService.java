package com.bits.sga.school.service;

import com.bits.sga.school.entity.Student;
import com.bits.sga.school.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public Student create(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public Student update(Long id, String name, String email, String major) {
        Student existing =
                studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        existing.setName(name);
        existing.setEmail(email);
        existing.setMajor(major);
        return studentRepository.save(existing);
    }
}
