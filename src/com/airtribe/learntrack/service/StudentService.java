package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.List;
import java.util.ArrayList;


public class StudentService {
    List<Student> studentList = new ArrayList<>();

    public void addStudent(String firstName, String lastName, String email, int batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentList.add(student);
        System.out.println("Student added with ID: " + id);
    }

    public void addStudent(String firstName , String lastname, int batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastname, batch);
        studentList.add(student);
        System.out.println("Student added with ID: " + id);
    }

    public Student findStudentById(int id) throws EntityNotFoundException{
        for(Student s : studentList){
            if(s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found");
    }

    public void removeStudent(int id) {
        try {
            Student s = findStudentById(id);
            s.setActive(false);
            System.out.println("Student removed (deactivated).");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void listStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : studentList) {
            System.out.println(
                    s.getId() + " | " +
                            s.getDisplayName() + " | " +
                            "Batch: " + s.getBatch() + " | " +
                            "Active: " + s.isActive()
            );
        }
    }

    public void updateStudent(int id, String email, int batch) {
        try {
            Student s = findStudentById(id);
            s.setEmail(email);
            s.setBatch(batch);
            System.out.println("Student updated.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }





}
