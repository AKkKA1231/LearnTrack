package com.airtribe.learntrack.util;

/** Central static ID counters keep in-memory entity identifiers unique. */
public final class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 2000;
    private static int enrollmentIdCounter = 3000;

    private IdGenerator() { }
    public static int getNextStudentId() { return ++studentIdCounter; }
    public static int getNextCourseId() { return ++courseIdCounter; }
    public static int getNextEnrollmentId() { return ++enrollmentIdCounter; }
}
