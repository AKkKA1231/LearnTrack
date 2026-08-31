package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<Student>();

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, "", batch);
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        Student student = new Student(IdGenerator.getNextStudentId(),
                InputValidator.requireText(firstName, "First name"),
                InputValidator.requireText(lastName, "Last name"),
                email == null ? "" : email.trim(),
                InputValidator.requireText(batch, "Batch"));
        students.add(student);
        return student;
    }

    public ArrayList<Student> listStudents() { return new ArrayList<Student>(students); }

    public Student findStudentById(int id) {
        for (Student student : students) if (student.getId() == id) return student;
        throw new EntityNotFoundException("Student", id);
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        student.setFirstName(InputValidator.requireText(firstName, "First name"));
        student.setLastName(InputValidator.requireText(lastName, "Last name"));
        student.setEmail(email == null ? "" : email.trim());
        student.setBatch(InputValidator.requireText(batch, "Batch"));
        return student;
    }

    public void deactivateStudent(int id) { findStudentById(id).setActive(false); }

    public void removeStudent(int id) {
        Student student = findStudentById(id);
        students.remove(student);
    }
}
