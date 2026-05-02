package com.bits.sga.school.controller;

import com.bits.sga.school.entity.Course;
import com.bits.sga.school.service.CourseService;
import com.bits.sga.school.web.form.CourseForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "courses";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("courseForm", new CourseForm());
        return "course-form";
    }

    @PostMapping
    public String create(
            @Valid @ModelAttribute("courseForm") CourseForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("courseForm", form);
            return "course-form";
        }
        Course course = mapToNewEntity(form);
        courseService.create(course);
        redirectAttributes.addFlashAttribute("success", "Course saved.");
        return "redirect:/courses";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Course course =
                courseService.findById(id).orElseThrow(() -> new IllegalArgumentException("Course not found"));
        model.addAttribute("courseForm", mapToForm(course));
        return "course-edit";
    }

    @PostMapping("/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("courseForm") CourseForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setId(id);
            model.addAttribute("courseForm", form);
            return "course-edit";
        }
        courseService.update(id, form.getCode(), form.getTitle(), form.getCredits());
        redirectAttributes.addFlashAttribute("success", "Course updated.");
        return "redirect:/courses";
    }

    private Course mapToNewEntity(CourseForm form) {
        Course course = new Course();
        course.setCode(form.getCode().trim());
        course.setTitle(form.getTitle().trim());
        course.setCredits(form.getCredits());
        return course;
    }

    private CourseForm mapToForm(Course course) {
        CourseForm form = new CourseForm();
        form.setId(course.getId());
        form.setCode(course.getCode());
        form.setTitle(course.getTitle());
        form.setCredits(course.getCredits());
        return form;
    }
}
