package com.example.StudentService.Repository;

import com.example.StudentService.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}