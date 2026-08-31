package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        Main application = new Main();
        application.showPolymorphismExample();
        application.run();
    }

    private void run() {
        boolean running = true;
        System.out.println("\nWelcome to LearnTrack");
        while (running) {
            printMainMenu();
            try {
                switch (readInt("Choose an option: ")) {
                    case 1: studentMenu(); break;
                    case 2: courseMenu(); break;
                    case 3: enrollmentMenu(); break;
                    case 0: running = false; break;
                    default: System.out.println("Please choose one of the displayed options.");
                }
            } catch (EntityNotFoundException | InvalidInputException exception) {
                System.out.println("Unable to continue: " + exception.getMessage());
            }
        }
        scanner.close();
        System.out.println("Thank you for using LearnTrack.");
    }

    private void printMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student management");
        System.out.println("2. Course management");
        System.out.println("3. Enrollment management");
        System.out.println("0. Exit");
    }

    private void studentMenu() {
        System.out.println("\n1. Add student  2. View all  3. Search by ID  4. Update  5. Deactivate  0. Back");
        switch (readInt("Choose an option: ")) {
            case 1: addStudent(); break;
            case 2: printList(studentService.listStudents(), "No students have been added."); break;
            case 3: System.out.println(studentService.findStudentById(readInt("Student ID: "))); break;
            case 4: updateStudent(); break;
            case 5: studentService.deactivateStudent(readInt("Student ID: ")); System.out.println("Student deactivated."); break;
            case 0: break;
            default: System.out.println("Invalid student menu option.");
        }
    }

    private void addStudent() {
        Student student = studentService.addStudent(readText("First name: "), readText("Last name: "),
                readText("Email (optional): "), readText("Batch: "));
        System.out.println("Created " + student);
    }

    private void updateStudent() {
        int id = readInt("Student ID: ");
        Student student = studentService.updateStudent(id, readText("First name: "), readText("Last name: "),
                readText("Email: "), readText("Batch: "));
        System.out.println("Updated " + student);
    }

    private void courseMenu() {
        System.out.println("\n1. Add course  2. View all  3. Search by ID  4. Activate  5. Deactivate  0. Back");
        switch (readInt("Choose an option: ")) {
            case 1: addCourse(); break;
            case 2: printList(courseService.listCourses(), "No courses have been added."); break;
            case 3: System.out.println(courseService.findCourseById(readInt("Course ID: "))); break;
            case 4: courseService.setCourseActive(readInt("Course ID: "), true); System.out.println("Course activated."); break;
            case 5: courseService.setCourseActive(readInt("Course ID: "), false); System.out.println("Course deactivated."); break;
            case 0: break;
            default: System.out.println("Invalid course menu option.");
        }
    }

    private void addCourse() {
        Course course = courseService.addCourse(readText("Course name: "), readText("Description: "),
                readInt("Duration in weeks: "));
        System.out.println("Created " + course);
    }

    private void enrollmentMenu() {
        System.out.println("\n1. Enroll student  2. View student's enrollments  3. Complete  4. Cancel  0. Back");
        switch (readInt("Choose an option: ")) {
            case 1: enrollStudent(); break;
            case 2: viewStudentEnrollments(); break;
            case 3: changeEnrollmentStatus(EnrollmentStatus.COMPLETED); break;
            case 4: changeEnrollmentStatus(EnrollmentStatus.CANCELLED); break;
            case 0: break;
            default: System.out.println("Invalid enrollment menu option.");
        }
    }

    private void enrollStudent() {
        Enrollment enrollment = enrollmentService.enrollStudent(readInt("Student ID: "), readInt("Course ID: "));
        System.out.println("Created " + enrollment);
    }

    private void viewStudentEnrollments() {
        ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(readInt("Student ID: "));
        printList(enrollments, "This student has no enrollments.");
    }

    private void changeEnrollmentStatus(EnrollmentStatus status) {
        Enrollment enrollment = enrollmentService.updateStatus(readInt("Enrollment ID: "), status);
        System.out.println("Enrollment is now " + enrollment.getStatus() + ".");
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        try { return Integer.parseInt(input.trim()); }
        catch (NumberFormatException exception) { throw new InvalidInputException("Please enter a valid whole number."); }
    }

    private String readText(String prompt) { System.out.print(prompt); return scanner.nextLine(); }

    private void printList(ArrayList<?> items, String emptyMessage) {
        if (items.isEmpty()) { System.out.println(emptyMessage); return; }
        for (Object item : items) System.out.println(item);
    }

    private void showPolymorphismExample() {
        Person student = new Student(1, "Demo", "Student", "Foundation Batch");
        Person trainer = new Trainer(2, "Demo", "Trainer", "trainer@example.com", "Core Java");
        Person[] people = { student, trainer };
        System.out.println("Polymorphism example:");
        for (Person person : people) System.out.println("- " + person.getDisplayName());
    }
}
