package com.uniremington.msstudents.service;

import com.uniremington.msstudents.client.CourseClient;
import com.uniremington.msstudents.entity.Enrollment;
import com.uniremington.msstudents.entity.Student;
import com.uniremington.msstudents.exception.StudentInactiveException;
import com.uniremington.msstudents.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseClient courseClient;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentService studentService,
            CourseClient courseClient) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseClient = courseClient;
    }

    public Enrollment enrollStudent(
            Long studentId,
            Long courseId) {

        Student student =
                studentService.getStudent(studentId);

        if (!student.isActive()) {
            throw new StudentInactiveException(
                    "Student is inactive");
        }

        courseClient.reserveSlot(courseId);

        Enrollment enrollment =
                new Enrollment();

        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollment.setStatus("ACTIVE");

        return enrollmentRepository.save(
                enrollment);
    }

    public Enrollment cancelEnrollment(
            Long enrollmentId) {

        Enrollment enrollment =
                enrollmentRepository.findById(
                                enrollmentId)
                        .orElseThrow();

        enrollment.setStatus("CANCELLED");

        courseClient.releaseSlot(
                enrollment.getCourseId());

        return enrollmentRepository.save(
                enrollment);
    }
}