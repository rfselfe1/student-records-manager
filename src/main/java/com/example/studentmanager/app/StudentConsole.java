package com.example.studentmanager.app;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.service.StudentService;

import java.nio.file.Path;
import java.util.Scanner;

public class StudentConsole {

    private final Scanner scanner;
    private final StudentService service;

    public StudentConsole(StudentService service) {
        this.scanner = new Scanner(System.in);
        this.service = service;
    }

    public void run() {

        while (true) {

            printMenu();
            String choice = scanner.nextLine().trim();

            try {

                switch (choice) {

                    case "1" -> addStudent();

                    case "2" ->
                            service.getAllStudents()
                                   .forEach(System.out::println);

                    case "3" -> findStudent();

                    case "4" -> updateStudent();

                    case "5" -> deleteStudent();

                    case "6" -> {
                        System.out.println("Goodbye!");
                        return;
                    }

                    case "7" -> searchStudents();

                    case "8" ->
                            service.getStudentsSortedById()
                                   .forEach(System.out::println);

                    case "9" ->
                            service.getStudentsSortedByName()
                                   .forEach(System.out::println);

                    case "10" -> addScore();

                    case "11" -> exportStudents();

                    default ->
                            System.out.println("Invalid menu option.");
                }

            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void printMenu() {

        System.out.println("\n=== STUDENT RECORDS MANAGER ===");
        System.out.println("1. Add student");
        System.out.println("2. List students");
        System.out.println("3. Find student");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Exit");
        System.out.println("7. Search students");
        System.out.println("8. Sort students by ID");
        System.out.println("9. Sort students by name");
        System.out.println("10. Add score to student");
        System.out.println("11. Export students to CSV");
        System.out.print("Choose an option: ");
    }

    private void addStudent() {

        int id = readInt("ID: ");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        service.addStudent(
                new Student(id, name, email)
        );

        System.out.println("Student added.");
    }

    private void findStudent() {

        int id = readInt("ID: ");

        System.out.println(service.findById(id));
    }

    private void updateStudent() {

        int id = readInt("ID: ");

        System.out.print("New name: ");
        String name = scanner.nextLine();

        System.out.print("New email: ");
        String email = scanner.nextLine();

        service.updateStudent(
                new Student(id, name, email)
        );

        System.out.println("Student updated.");
    }

    private void deleteStudent() {

        int id = readInt("ID: ");

        service.deleteStudent(id);

        System.out.println("Student deleted.");
    }

    private void searchStudents() {

        System.out.print("Search name or email: ");
        String query = scanner.nextLine();

        service.searchStudents(query)
               .forEach(System.out::println);
    }

    private void addScore() {

        int id = readInt("Student ID: ");
        int score = readInt("Score (0-100): ");

        Student student = service.findById(id);

        student.addScore(score);

        service.updateStudent(student);

        System.out.println(
                "Score added. Average: "
                        + student.getAverageScore()
        );
    }

    private void exportStudents() {

        service.exportToCsv(
                Path.of("students.csv")
        );

        System.out.println(
                "Students exported to students.csv"
        );
    }

    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                return Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException ex) {
                System.out.println(
                        "Please enter a valid integer."
                );
            }
        }
    }
}






