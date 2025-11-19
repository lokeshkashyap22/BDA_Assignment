package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;
    public CourseController(CourseService courseService){ this.courseService = courseService; }

    @GetMapping("/list")
    public String list(Model m){
        m.addAttribute("courses", courseService.listAll());
        return "courses";
    }

    @GetMapping("/add")
    public String addForm(Model m){
        m.addAttribute("course", new Course());
        return "add-course";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Course course){
        courseService.save(course);
        return "redirect:/courses/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model m){
        m.addAttribute("course", courseService.findById(id));
        return "update-course";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute Course course){
        Course existing = courseService.findById(id);
        existing.setTitle(course.getTitle());
        existing.setCode(course.getCode());
        courseService.save(existing);
        return "redirect:/courses/list";
    }
}
