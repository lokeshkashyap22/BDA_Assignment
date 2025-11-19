package com.example.demo;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.stream.IntStream;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // populate DB with 10 courses and 10 students (each student has two courses)
    @Bean
    CommandLineRunner initData(CourseRepository courseRepo, StudentRepository studentRepo) {
        return args -> {
            List<Course> courses = IntStream.rangeClosed(1,10)
                    .mapToObj(i -> new Course(null, "Course " + i, "CSE" + (100 + i)))
                    .map(courseRepo::save)
                    .toList();

            for (int i=1;i<=10;i++) {
                Student s = new Student();
                s.setName("Student " + i);
                s.setEmail("s" + i + "@example.edu");
                s.getCourses().add(courses.get((i-1)%10));
                s.getCourses().add(courses.get((i)%10));
                studentRepo.save(s);
            }
        };
    }
}
