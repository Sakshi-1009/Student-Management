package com.bits.sga.school.service;

import com.bits.sga.school.entity.Course;
import com.bits.sga.school.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    @Transactional
    public Course create(Course course) {
        return courseRepository.save(course);
    }

    @Transactional
    public Course update(Long id, String code, String title, int credits) {
        Course existing =
                courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Course not found"));
        existing.setCode(code);
        existing.setTitle(title);
        existing.setCredits(credits);
        return courseRepository.save(existing);
    }
}
