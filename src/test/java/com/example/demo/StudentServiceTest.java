package com.example.demo;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock StudentRepository studentRepo;
    @Mock CourseRepository courseRepo;
    @InjectMocks StudentService service;

    @Test
    void createStudent_assignsCoursesAndSaves() {
        Course c = new Course(1L, "C1", "C101");
        when(courseRepo.findAllById(List.of(1L))).thenReturn(List.of(c));
        when(studentRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        Student s = new Student();
        s.setName("X"); s.setEmail("x@e.com");
        Student out = service.createStudent(s, List.of(1L));
        assertThat(out.getCourses()).hasSize(1);
        verify(studentRepo).save(any());
    }
}
