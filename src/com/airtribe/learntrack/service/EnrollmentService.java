package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollmentList = new ArrayList<>();

    public void enrollStudent(int studentId, int courseId) {
        int id = IdGenerator.getNextEnrollmentIdCounterId();

        Enrollment enrollment = new Enrollment(id,studentId,courseId,LocalDate.now());
        enrollmentList.add(enrollment);
        System.out.println("Student enrolled successfully.");
    }


    public void listEnrollments() {
        if (enrollmentList.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment e : enrollmentList) {
            System.out.println(
                    "Enrollment ID: " + e.getId() +
                            " | Student ID: " + e.getStudentId() +
                            " | Course ID: " + e.getCourseId() +
                            " | Date: " + e.getEnrollmentDate() +
                            " | Status: " + e.getStatus()
            );
        }
    }


    public Enrollment findEnrollmentById(int id) {
        for (Enrollment e : enrollmentList) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public void updateEnrollmentStatus(int id, String status) {
        Enrollment e = findEnrollmentById(id);

        if (e == null) {
            System.out.println("Enrollment not found.");
            return;
        }

        e.setStatus(status);
        System.out.println("Enrollment status updated.");
    }
}