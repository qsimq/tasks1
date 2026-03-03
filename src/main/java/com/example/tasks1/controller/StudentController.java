package com.example.tasks1.controller;

import com.example.tasks1.entity.Student;
import com.example.tasks1.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private UniversityService universityService;

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student savedStudent = universityService.saveStudentWithProfile(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<Student> assignToCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        Student student = universityService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student student = universityService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        universityService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}