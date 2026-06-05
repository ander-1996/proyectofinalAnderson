package com.uniremington.mscourses.service;

import com.uniremington.mscourses.entity.Course;
import com.uniremington.mscourses.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository repository;

    @InjectMocks
    private CourseService service;

    @Test
    void shouldGetCourseById() {

        Course course = new Course(
                1L,
                "Java",
                10
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        Course result =
                service.getCourseById(1L);

        assertEquals(
                "Java",
                result.getName()
        );
    }
}