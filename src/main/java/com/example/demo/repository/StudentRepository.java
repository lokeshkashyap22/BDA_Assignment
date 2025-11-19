package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.code = :code")
    List<Student> findStudentsByCourseCode(@Param("code") String code);

    // returns pairs [studentName, courseTitle]
    @Query("SELECT s.name, c.title FROM Student s JOIN s.courses c")
    List<Object[]> fetchStudentCoursePairs();
}
