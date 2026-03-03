package com.example.tasks1.controller;

import com.example.tasks1.entity.Course;
import com.example.tasks1.entity.Lesson;
import com.example.tasks1.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private UniversityService universityService;

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        Course savedCourse = universityService.saveCourse(course);
        return new ResponseEntity<>(savedCourse, HttpStatus.CREATED);
    }

    @PostMapping("/{courseId}/lessons")
    public ResponseEntity<Course> addLessons(
            @PathVariable Long courseId,
            @RequestBody List<Lesson> lessons) {
        Course course = universityService.addLessonsToCourse(courseId, lessons);
        return ResponseEntity.ok(course);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourse(@PathVariable Long id) {
        Course course = universityService.getCourseById(id);
        return ResponseEntity.ok(course);
    }
}
