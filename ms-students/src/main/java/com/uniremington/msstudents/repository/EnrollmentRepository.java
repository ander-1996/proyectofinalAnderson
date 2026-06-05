package com.uniremington.msstudents.repository;

import com.uniremington.msstudents.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}