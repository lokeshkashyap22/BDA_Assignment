package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repo;
    public CourseService(CourseRepository repo){ this.repo = repo; }
    public List<Course> listAll(){ return repo.findAll(); }
    public Course save(Course c){ return repo.save(c); }
    public Course findById(Long id){ return repo.findById(id).orElseThrow(() -> new RuntimeException("Course not found")); }
}
