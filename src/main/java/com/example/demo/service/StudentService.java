package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(StudentRepository studentRepo, CourseRepository courseRepo){
        this.studentRepo = studentRepo; this.courseRepo = courseRepo;
    }

    @Transactional
    public Student createStudent(Student s, List<Long> courseIds) {
        if (courseIds != null && !courseIds.isEmpty()) {
            s.setCourses(courseRepo.findAllById(courseIds).stream().collect(Collectors.toSet()));
        }
        return studentRepo.save(s);
    }

    public List<Student> listAll(){ return studentRepo.findAll(); }

    public Student findById(Long id){ return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found")); }

    @Transactional
    public Student updateStudent(Long id, Student updated, List<Long> courseIds) {
        Student s = findById(id);
        s.setName(updated.getName());
        s.setEmail(updated.getEmail());
        if (courseIds != null) {
            s.setCourses(courseRepo.findAllById(courseIds).stream().collect(Collectors.toSet()));
        }
        return studentRepo.save(s);
    }
}
