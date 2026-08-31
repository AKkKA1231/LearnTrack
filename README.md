# LearnTrack — Student & Course Management System

LearnTrack is a menu-driven Core Java console application for managing students, courses, and enrollments. It demonstrates Java fundamentals, encapsulation, constructor overloading, inheritance, polymorphism, static members, `ArrayList`, control flow, and basic exception handling without frameworks or a database.

## Features

- Add, list, search, update, and deactivate students.
- Add, list, search, activate, and deactivate courses.
- Enroll active students in active courses.
- View a student's enrollments.
- Complete or cancel enrollments.
- Reject invalid input, missing IDs, duplicate active enrollments, and invalid state changes with clear messages.

## Project structure

```text
LearnTrack/
├── docs/                         Setup, JVM basics, and design notes
├── src/com/airtribe/learntrack/
│   ├── entity/                   Person, Student, Trainer, Course, Enrollment
│   ├── service/                  Student, course, and enrollment logic
│   ├── exception/                Custom application exceptions
│   ├── util/                     ID generation and validation
│   └── ui/Main.java              Console menus and user input
└── README.md
```

## Compile and run

Install JDK 17 or newer. From the `LearnTrack` directory:

```bash
mkdir out
javac -d out src/com/airtribe/learntrack/entity/*.java src/com/airtribe/learntrack/exception/*.java src/com/airtribe/learntrack/util/*.java src/com/airtribe/learntrack/service/*.java src/com/airtribe/learntrack/ui/*.java
java -cp out com.airtribe.learntrack.ui.Main
```

On Windows PowerShell, use `New-Item -ItemType Directory -Force out` instead of `mkdir out` if required.

## Class diagram

```mermaid
classDiagram
    class Person {
      -int id
      -String firstName
      -String lastName
      -String email
      +getDisplayName() String
    }
    class Student {
      -String batch
      -boolean active
      +getDisplayName() String
    }
    class Trainer {
      -String specialization
      +getDisplayName() String
    }
    class Course {
      -int id
      -String courseName
      -String description
      -int durationInWeeks
      -boolean active
    }
    class Enrollment {
      -int id
      -int studentId
      -int courseId
      -LocalDate enrollmentDate
      -EnrollmentStatus status
    }
    class StudentService
    class CourseService
    class EnrollmentService
    class IdGenerator

    Person <|-- Student
    Person <|-- Trainer
    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    Enrollment --> Student : studentId
    Enrollment --> Course : courseId
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
```

## Documentation

- [Setup instructions](docs/Setup_Instructions.md)
- [JVM basics](docs/JVM_Basics.md)
- [Design notes](docs/Design_Notes.md)

## Data storage

All records are stored in memory using `ArrayList`. Data resets whenever the program exits, as required by the project brief.
