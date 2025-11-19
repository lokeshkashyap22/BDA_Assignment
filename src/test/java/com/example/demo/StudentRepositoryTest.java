package com.example.demo;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {
    @Autowired StudentRepository studentRepo;
    @Autowired CourseRepository courseRepo;

    @Test
    void fetchStudentCoursePairs_customQuery() {
        Course c = courseRepo.save(new Course(null, "T1", "T101"));
        Student s = new Student();
        s.setName("A"); s.setEmail("a@e.com");
        s.getCourses().add(c);
        studentRepo.save(s);

        List<Object[]> pairs = studentRepo.fetchStudentCoursePairs();
        assertThat(pairs).isNotEmpty();
    }
}
