package com.uniremington.msstudents.service;

import com.uniremington.msstudents.entity.Student;
import com.uniremington.msstudents.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void shouldGetStudent() {

        Student student = new Student(
                1L,
                "Anderson",
                true
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result =
                service.getStudent(1L);

        assertEquals(
                "Anderson",
                result.getFullName()
        );
    }
}