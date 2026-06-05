package com.uniremington.mscourses.repository;

import com.uniremington.mscourses.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}