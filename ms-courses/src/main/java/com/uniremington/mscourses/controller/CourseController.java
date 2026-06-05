package com.uniremington.mscourses.controller;

import com.uniremington.mscourses.dto.CourseDTO;
import com.uniremington.mscourses.entity.Course;
import com.uniremington.mscourses.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public Course createCourse(
            @RequestBody CourseDTO dto) {

        return service.saveCourse(dto);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourse(
            @PathVariable Long id) {

        return service.getCourseById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable Long id) {

        service.deleteCourse(id);
    }

    @PutMapping("/{id}/reserve")
    public Course reserveSlot(
            @PathVariable Long id) {

        return service.reserveSlot(id);
    }

    @PutMapping("/{id}/release")
    public Course releaseSlot(
            @PathVariable Long id) {

        return service.releaseSlot(id);
    }
}