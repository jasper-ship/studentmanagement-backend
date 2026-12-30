
package com.example.StudentService.service;

import com.example.StudentService.exception.ResourceNotFoundException;
import com.example.StudentService.Model.Student;
import com.example.StudentService.Repository.StudentRepository;
import com.example.StudentService.Client.CourseClient;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.example.StudentService.DTO.CourseDTO;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final CourseClient courseClient;


    public StudentService(
            StudentRepository repository,
            CourseClient courseClient) {

        this.repository = repository;
        this.courseClient = courseClient;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found: " + id));
    }

    // Save student
    public Student saveStudent(Student student) {
        student.setId(null);
        return repository.save(student);
    }

    // Update student
    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = getStudentById(id);

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setPhone(updatedStudent.getPhone());
        student.setDepartment(updatedStudent.getDepartment());

        return repository.save(student);
    }

    // Delete student
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }

    // Get course details using OpenFeign
    public String getCourseDetails(Long id) {
        return courseClient.getCourseById(id).toString();
    }
}
