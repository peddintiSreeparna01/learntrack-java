package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courseList = new ArrayList<>();

    public void addCourse(String name, String description, int duration) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, name, description, duration);
        courseList.add(course);
        System.out.println("Course added with ID: " + id);
    }

    public void listCourses() {
        if (courseList.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course c : courseList) {
            System.out.println(
                    c.getId() + " | " +
                            c.getCourseName() + " | " +
                            "Duration: " + c.getDurationInWeeks() + " | " +
                            "Active: " + c.isActive()
            );
        }
    }

    public Course findCourseById(int id) {
        for (Course c : courseList) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public void deactivateCourse(int id) {
        Course c = findCourseById(id);

        if (c == null) {
            System.out.println("Course not found.");
            return;
        }

        c.setActive(false);
        System.out.println("Course deactivated.");
    }
}