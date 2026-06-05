package com.uniremington.msstudents.controller;

import com.uniremington.msstudents.dto.StudentDTO;
import com.uniremington.msstudents.entity.Student;
import com.uniremington.msstudents.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student createStudent(
            @RequestBody StudentDTO dto) {

        return service.createStudent(dto);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @PutMapping("/{id}/status")
    public Student updateStatus(
            @PathVariable Long id,
            @RequestParam boolean active) {

        return service.updateStudentStatus(id, active);
    }
}