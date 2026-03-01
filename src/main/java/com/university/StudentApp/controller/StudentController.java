package com.university.StudentApp.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.university.StudentApp.exception.InvalidInputException;
import com.university.StudentApp.exception.StudentNotFoundException;
import com.university.StudentApp.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

    private List<Student> students = Arrays.asList(
            new Student(1L, "Rahul", "CSE"),
            new Student(2L, "Anjali", "ECE"),
            new Student(3L, "Kiran", "MECH")
    );

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {

        // Check if ID is number
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number");
        }

        Long studentId = Long.parseLong(id);

        return students.stream()
                .filter(student -> student.getId().equals(studentId))
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: " + studentId));
    }
}