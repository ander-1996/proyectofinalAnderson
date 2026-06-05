package com.uniremington.msstudents.repository;

import com.uniremington.msstudents.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}