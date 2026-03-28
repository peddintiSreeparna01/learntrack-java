package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 2026;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 0;

    public static int getNextStudentId(){
        return studentIdCounter++;
    }
    public static int getNextCourseId(){
        return courseIdCounter++;
    }
    public static int getNextEnrollmentIdCounterId(){
        return enrollmentIdCounter++;
    }

}
