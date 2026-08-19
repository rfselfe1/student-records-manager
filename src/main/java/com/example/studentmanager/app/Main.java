package com.example.studentmanager.app;

import com.example.studentmanager.repository.JsonStudentRepository;
import com.example.studentmanager.service.StudentService;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService(
                new JsonStudentRepository(
                        Path.of("students.json")
                )
        );

        StudentConsole console =
                new StudentConsole(service);

        console.run();
    }
}