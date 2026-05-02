package com.bits.sga.school.controller;

import com.bits.sga.school.dto.StudentCourseRow;
import com.bits.sga.school.service.EnrollmentQueryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class EnrollmentViewController {

    private final EnrollmentQueryService enrollmentQueryService;

    public EnrollmentViewController(EnrollmentQueryService enrollmentQueryService) {
        this.enrollmentQueryService = enrollmentQueryService;
    }

    @GetMapping("/enrollments")
    public ModelAndView listJoin() {
        List<StudentCourseRow> rows = enrollmentQueryService.findAllJoinedRows();
        return new ModelAndView("enrollments", "rows", rows);
    }
}
