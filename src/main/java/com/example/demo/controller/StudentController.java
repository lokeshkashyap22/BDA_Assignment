package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.StudentService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final CourseRepository courseRepo;

    public StudentController(StudentService studentService, CourseRepository courseRepo){
        this.studentService = studentService; this.courseRepo = courseRepo;
    }

    @GetMapping("/list")
    public String list(Model m){
        m.addAttribute("students", studentService.listAll());
        return "students";
    }

    @GetMapping("/add")
    public String addForm(Model m){
        m.addAttribute("student", new Student());
        m.addAttribute("courses", courseRepo.findAll());
        return "add-student";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Student student,
                      @RequestParam(value="courseIds", required=false) List<Long> courseIds,
                      RedirectAttributes ra) {
        try {
            studentService.createStudent(student, courseIds);
            ra.addFlashAttribute("success", "Student created");
            return "redirect:/students/list";
        } catch (DataIntegrityViolationException ex){
            ra.addFlashAttribute("error", "Integrity error: " + ex.getMostSpecificCause().getMessage());
            return "redirect:/students/add";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model m){
        m.addAttribute("student", studentService.findById(id));
        m.addAttribute("courses", courseRepo.findAll());
        return "update-student";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Student student,
                         @RequestParam(value="courseIds", required=false) List<Long> courseIds,
                         RedirectAttributes ra) {
        studentService.updateStudent(id, student, courseIds);
        ra.addFlashAttribute("success", "Updated");
        return "redirect:/students/list";
    }
}
