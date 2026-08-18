package com.example.studentmanager.app;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.JsonStudentRepository;
import com.example.studentmanager.service.StudentService;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService service = new StudentService(
                new JsonStudentRepository(Path.of("students.json"))
        );

        while (true) {

            printMenu();
            String choice = scanner.nextLine().trim();

            try {

                switch (choice) {

                    case "1" -> addStudent(scanner, service);

                    case "2" ->
                            service.getAllStudents()
                                   .forEach(System.out::println);

                    case "3" -> findStudent(scanner, service);

                    case "4" -> updateStudent(scanner, service);

                    case "5" -> deleteStudent(scanner, service);

                    case "6" -> {
                        System.out.println("Goodbye!");
                        return;
                    }

                    case "7" -> searchStudents(scanner, service);

                    case "8" ->
                            service.getStudentsSortedById()
                                   .forEach(System.out::println);

                    case "9" ->
                            service.getStudentsSortedByName()
                                   .forEach(System.out::println);

                    case "10" -> addScore(scanner, service);

                    case "11" -> exportStudents(service);

                    default ->
                            System.out.println("Invalid menu option.");
                }

            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {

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

    private static void addStudent(
            Scanner scanner,
            StudentService service) {

        int id = readInt(scanner, "ID: ");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        service.addStudent(
                new Student(id, name, email)
        );

        System.out.println("Student added.");
    }

    private static void findStudent(
            Scanner scanner,
            StudentService service) {

        int id = readInt(scanner, "ID: ");

        System.out.println(service.findById(id));
    }

    private static void updateStudent(
            Scanner scanner,
            StudentService service) {

        int id = readInt(scanner, "ID: ");

        System.out.print("New name: ");
        String name = scanner.nextLine();

        System.out.print("New email: ");
        String email = scanner.nextLine();

        service.updateStudent(
                new Student(id, name, email)
        );

        System.out.println("Student updated.");
    }

    private static void deleteStudent(
            Scanner scanner,
            StudentService service) {

        int id = readInt(scanner, "ID: ");

        service.deleteStudent(id);

        System.out.println("Student deleted.");
    }

    private static void searchStudents(
            Scanner scanner,
            StudentService service) {

        System.out.print("Search name or email: ");
        String query = scanner.nextLine();

        service.searchStudents(query)
               .forEach(System.out::println);
    }

    private static void addScore(
            Scanner scanner,
            StudentService service) {

        int id = readInt(scanner, "Student ID: ");
        int score = readInt(scanner, "Score (0-100): ");

        Student student = service.findById(id);

        student.addScore(score);

        service.updateStudent(student);

        System.out.println(
                "Score added. Average: "
                        + student.getAverageScore()
        );
    }

    private static void exportStudents(
            StudentService service) {

        service.exportToCsv(
                Path.of("students.csv")
        );

        System.out.println(
                "Students exported to students.csv"
        );
    }

    private static int readInt(
            Scanner scanner,
            String prompt) {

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