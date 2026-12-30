
package com.example.StudentService.Controller;

import com.example.StudentService.Model.Student;
import com.example.StudentService.DTO.CourseDTO;
import com.example.StudentService.Client.CourseClient;
import com.example.StudentService.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private Environment env;

    private final StudentService service;
    private final CourseClient courseClient;

    public StudentController(
            StudentService service,
            CourseClient courseClient) {

        this.service = service;
        this.courseClient = courseClient;
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {

        System.out.println(
                "Running StudentService on port: "
                        + env.getProperty("local.server.port")
        );

        return service.getStudentById(id);
    }

    // Add student
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        return service.updateStudent(id, student);
    }

    // Delete student
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }

    // OPENFEIGN: Get course details through CourseService
    @GetMapping("/{studentId}/course/{courseId}")
    public CourseDTO getStudentCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        // Check whether student exists
        service.getStudentById(studentId);

        // Call CourseService using OpenFeign
        return courseClient.getCourseById(courseId);
    }
}
