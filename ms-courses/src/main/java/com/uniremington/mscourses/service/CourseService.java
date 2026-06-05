package com.uniremington.mscourses.service;

import com.uniremington.mscourses.dto.CourseDTO;
import com.uniremington.mscourses.entity.Course;
import com.uniremington.mscourses.exception.NoSlotsAvailableException;
import com.uniremington.mscourses.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course saveCourse(CourseDTO dto) {

        Course course = new Course();

        course.setName(dto.getName());
        course.setAvailableSlots(dto.getAvailableSlots());

        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
    }

    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }

    public Course reserveSlot(Long courseId) {

        Course course = getCourseById(courseId);

        if (course.getAvailableSlots() <= 0) {
            throw new NoSlotsAvailableException(
                    "No available slots");
        }

        course.setAvailableSlots(
                course.getAvailableSlots() - 1);

        return repository.save(course);
    }

    public Course releaseSlot(Long courseId) {

        Course course = getCourseById(courseId);

        course.setAvailableSlots(
                course.getAvailableSlots() + 1);

        return repository.save(course);
    }
}