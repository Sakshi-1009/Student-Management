package com.bits.sga.school.controller;

import com.bits.sga.school.entity.Student;
import com.bits.sga.school.service.StudentService;
import com.bits.sga.school.web.form.StudentForm;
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
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("studentForm", new StudentForm());
        return "student-form";
    }

    @PostMapping
    public String create(
            @Valid @ModelAttribute("studentForm") StudentForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("studentForm", form);
            return "student-form";
        }
        Student student = mapToNewEntity(form);
        studentService.create(student);
        redirectAttributes.addFlashAttribute("success", "Student saved.");
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Student student =
                studentService.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        model.addAttribute("studentForm", mapToForm(student));
        return "student-edit";
    }

    @PostMapping("/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("studentForm") StudentForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            form.setId(id);
            model.addAttribute("studentForm", form);
            return "student-edit";
        }
        studentService.update(id, form.getName(), form.getEmail(), form.getMajor());
        redirectAttributes.addFlashAttribute("success", "Student updated.");
        return "redirect:/students";
    }

    private Student mapToNewEntity(StudentForm form) {
        Student student = new Student();
        student.setName(form.getName());
        student.setEmail(form.getEmail());
        student.setMajor(form.getMajor());
        return student;
    }

    private StudentForm mapToForm(Student student) {
        StudentForm form = new StudentForm();
        form.setId(student.getId());
        form.setName(student.getName());
        form.setEmail(student.getEmail());
        form.setMajor(student.getMajor());
        return form;
    }
}
