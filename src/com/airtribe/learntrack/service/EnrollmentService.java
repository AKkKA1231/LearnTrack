package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;

public class EnrollmentService {
    private final ArrayList<Enrollment> enrollments = new ArrayList<Enrollment>();
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService; this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);
        if (!student.isActive()) throw new InvalidInputException("Inactive students cannot be enrolled.");
        if (!course.isActive()) throw new InvalidInputException("Students cannot join an inactive course.");
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && enrollment.getCourseId() == courseId
                    && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("This student already has an active enrollment in the course.");
            }
        }
        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId, LocalDate.now());
        enrollments.add(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> getEnrollmentsForStudent(int studentId) {
        studentService.findStudentById(studentId);
        ArrayList<Enrollment> matches = new ArrayList<Enrollment>();
        for (Enrollment enrollment : enrollments) if (enrollment.getStudentId() == studentId) matches.add(enrollment);
        return matches;
    }

    public Enrollment updateStatus(int enrollmentId, EnrollmentStatus status) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (status == null) throw new InvalidInputException("Enrollment status is required.");
        enrollment.setStatus(status);
        return enrollment;
    }

    public Enrollment findEnrollmentById(int id) {
        for (Enrollment enrollment : enrollments) if (enrollment.getId() == id) return enrollment;
        throw new EntityNotFoundException("Enrollment", id);
    }
}
