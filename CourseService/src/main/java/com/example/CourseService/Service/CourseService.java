package com.example.CourseService.Service;


import com.example.CourseService.Model.Course;
import com.example.CourseService.Repository.CourseRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourse(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found: " + id));
    }

    public Course saveCourse(Course course) {
        course.setId(null);
        return repository.save(course);
    }

    public Course updateCourse(Long id, Course updated) {
        Course course = getCourse(id);

        course.setCourseName(updated.getCourseName());
        course.setDuration(updated.getDuration());
        course.setDescription(updated.getDescription());

        return repository.save(course);
    }

    public void deleteCourse(Long id) {
        repository.delete(getCourse(id));
    }
}