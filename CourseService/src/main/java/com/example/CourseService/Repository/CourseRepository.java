package com.example.CourseService.Repository;



import com.example.CourseService.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository
        extends JpaRepository<Course, Long> {
}