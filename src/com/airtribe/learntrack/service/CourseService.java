package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<Course>();

    public Course addCourse(String name, String description, int durationInWeeks) {
        Course course = new Course(IdGenerator.getNextCourseId(),
                InputValidator.requireText(name, "Course name"), description == null ? "" : description.trim(),
                InputValidator.requirePositive(durationInWeeks, "Duration"));
        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() { return new ArrayList<Course>(courses); }

    public Course findCourseById(int id) {
        for (Course course : courses) if (course.getId() == id) return course;
        throw new EntityNotFoundException("Course", id);
    }

    public void setCourseActive(int id, boolean active) { findCourseById(id).setActive(active); }
}
