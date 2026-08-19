package com.example.studentmanager.app;

import com.example.studentmanager.repository.JdbcStudentRepository;
import com.example.studentmanager.service.StudentService;

public class Main {

    public static void main(String[] args) {

        String dbUrl =
                "jdbc:mysql://localhost:3306/student_records";

        String dbUser =
                System.getenv("STUDENT_DB_USER");

        String dbPassword =
                System.getenv("STUDENT_DB_PASSWORD");

        StudentService service =
                new StudentService(
                        new JdbcStudentRepository(
                                dbUrl,
                                dbUser,
                                dbPassword
                        )
                );

        StudentConsole console =
                new StudentConsole(service);

        console.run();
    }
}