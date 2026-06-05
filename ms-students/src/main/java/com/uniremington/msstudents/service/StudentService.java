package com.uniremington.msstudents.service;

import com.uniremington.msstudents.dto.StudentDTO;
import com.uniremington.msstudents.entity.Student;
import com.uniremington.msstudents.exception.StudentNotFoundException;
import com.uniremington.msstudents.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student createStudent(StudentDTO dto) {

        Student student = new Student();

        student.setFullName(dto.getFullName());
        student.setActive(dto.isActive());

        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudent(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found"));
    }

    public Student updateStudentStatus(Long id,
                                       boolean active) {

        Student student = getStudent(id);

        student.setActive(active);

        return repository.save(student);
    }
}