package com.uniremington.msstudents.controller;

import com.uniremington.msstudents.entity.Enrollment;
import com.uniremington.msstudents.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(
            EnrollmentService service) {

        this.service = service;
    }

    @PostMapping
    public Enrollment enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {

        return service.enrollStudent(
                studentId,
                courseId);
    }

    @PutMapping("/{id}/cancel")
    public Enrollment cancelEnrollment(
            @PathVariable Long id) {

        return service.cancelEnrollment(id);
    }
}