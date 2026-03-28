package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n===== LearnTrack Menu =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    studentMenu(sc, studentService);
                    break;
                case 2:
                    courseMenu(sc, courseService);
                    break;
                case 3:
                    enrollmentMenu(sc, enrollmentService);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    // ================= STUDENT MENU =================
    public static void studentMenu(Scanner sc, StudentService studentService) {

        System.out.println("\n--- Student Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");

        int choice;

        try {
            choice = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        switch (choice) {
            case 1:
                sc.nextLine();
                System.out.print("First Name: ");
                String fn = sc.nextLine();
                System.out.print("Last Name: ");
                String ln = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Batch: ");
                int batch = sc.nextInt();

                studentService.addStudent(fn, ln, email, batch);
                break;

            case 2:
                studentService.listStudents();
                break;

            case 3:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                try {
                    System.out.println(studentService.findStudentById(id));
                } catch (EntityNotFoundException e) {
                    System.out.println(e.getMessage());
                }
                break;

            case 4:
                System.out.print("Enter ID: ");
                studentService.removeStudent(sc.nextInt());
                break;

            default:
                System.out.println("Invalid option!");
        }
    }

    // ================= COURSE MENU =================
    public static void courseMenu(Scanner sc, CourseService courseService) {

        System.out.println("\n--- Course Menu ---");
        System.out.println("1. Add Course");
        System.out.println("2. View Courses");
        System.out.println("3. Deactivate Course");

        int choice;

        try {
            choice = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        switch (choice) {
            case 1:
                sc.nextLine();
                System.out.print("Course Name: ");
                String name = sc.nextLine();
                System.out.print("Description: ");
                String desc = sc.nextLine();
                System.out.print("Duration (weeks): ");
                int duration = sc.nextInt();

                courseService.addCourse(name, desc, duration);
                break;

            case 2:
                courseService.listCourses();
                break;

            case 3:
                System.out.print("Enter Course ID: ");
                courseService.deactivateCourse(sc.nextInt());
                break;

            default:
                System.out.println("Invalid option!");
        }
    }

    // ================= ENROLLMENT MENU =================
    public static void enrollmentMenu(Scanner sc, EnrollmentService enrollmentService) {

        System.out.println("\n--- Enrollment Menu ---");
        System.out.println("1. Enroll Student");
        System.out.println("2. View Enrollments");
        System.out.println("3. Update Enrollment Status");

        int choice;

        try {
            choice = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        switch (choice) {
            case 1:
                System.out.print("Student ID: ");
                int sid = sc.nextInt();
                System.out.print("Course ID: ");
                int cid = sc.nextInt();

                enrollmentService.enrollStudent(sid, cid);
                break;

            case 2:
                enrollmentService.listEnrollments();
                break;

            case 3:
                System.out.print("Enrollment ID: ");
                int eid = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Status (ACTIVE/COMPLETED/CANCELLED): ");
                String status = sc.nextLine();

                enrollmentService.updateEnrollmentStatus(eid, status);
                break;

            default:
                System.out.println("Invalid option!");
        }
    }
}