package com.example.courseapi.controller;

import com.example.courseapi.dto.CourseDTO;
import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public String create(@RequestBody CourseDTO dto) throws Exception {
        service.processAndSave(dto);
        return "Course created successfully!";
    }

    @GetMapping
    public List<Course> getAll() throws Exception {
        return service.getAllCourses();
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody CourseDTO dto) throws Exception {
        service.updateCourse(id, dto);
        return "Course updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) throws Exception {
        service.deleteCourse(id);
        return "Course deleted successfully!";
    }
}