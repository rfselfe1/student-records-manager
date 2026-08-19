package com.example.studentmanager.service;

import com.example.studentmanager.exception.StudentNotFoundException;
import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public class StudentService {

    private final StudentRepository repository;

    private static final Logger logger =
            Logger.getLogger(StudentService.class.getName());

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student findById(int id) {
        return repository.findById(id)
                .orElseThrow(
                        () -> new StudentNotFoundException(id)
                );
    }

    public void addStudent(Student student) {

        validateStudent(student);

        // Prevent duplicate IDs
        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException(
                    "A student with this ID already exists."
            );
        }

        List<Student> students =
                new ArrayList<>(repository.findAll());

        students.add(student);

        repository.saveAll(students);

        logger.info(
                "Student added with ID: " + student.getId()
        );
    }

    public void updateStudent(Student student) {

        validateStudent(student);

        List<Student> students =
                new ArrayList<>(repository.findAll());

        boolean updated = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId()
                    == student.getId()) {

                students.set(i, student);
                updated = true;
                break;
            }
        }

        if (!updated) {
            throw new StudentNotFoundException(
                    student.getId()
            );
        }

        repository.saveAll(students);

        logger.info(
                "Student updated with ID: "
                        + student.getId()
        );
    }

    public void deleteStudent(int id) {

        List<Student> students =
                new ArrayList<>(repository.findAll());

        boolean removed =
                students.removeIf(
                        student -> student.getId() == id
                );

        if (!removed) {
            throw new StudentNotFoundException(id);
        }

        repository.saveAll(students);

        logger.info(
                "Student deleted with ID: " + id
        );
    }

    // EXTENSION 1 - SEARCH
    public List<Student> searchStudents(String query) {

        String search = query.toLowerCase();

        return repository.findAll()
                .stream()
                .filter(student ->
                        student.getName()
                                .toLowerCase()
                                .contains(search)
                        ||
                        student.getEmail()
                                .toLowerCase()
                                .contains(search)
                )
                .toList();
    }

    // EXTENSION 2 - SORT BY ID
    public List<Student> getStudentsSortedById() {

        return repository.findAll()
                .stream()
                .sorted(
                        Comparator.comparingInt(
                                Student::getId
                        )
                )
                .toList();
    }

    // EXTENSION 2 - SORT BY NAME
    public List<Student> getStudentsSortedByName() {

        return repository.findAll()
                .stream()
                .sorted(
                        Comparator.comparing(
                                Student::getName
                        )
                )
                .toList();
    }

    // EXTENSION 4 - CSV EXPORT
    public void exportToCsv(Path path) {

        List<Student> students =
                repository.findAll();

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "id,name,email,course,averageScore\n"
        );

        for (Student student : students) {

            csv.append(student.getId()).append(",")
                    .append(student.getName()).append(",")
                    .append(student.getEmail()).append(",")
                    .append(student.getCourse()).append(",")
                    .append(student.getAverageScore())
                    .append("\n");
        }

        try {

            Files.writeString(
                    path,
                    csv.toString()
            );

            logger.info(
                    "Student records exported to CSV: "
                            + path
            );

        } catch (IOException ex) {

            throw new RuntimeException(
                    "Could not export student data to CSV",
                    ex
            );
        }
    }

    private void validateStudent(Student student) {

        if (student.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Student ID must be greater than zero."
            );
        }

        if (student.getName() == null
                || student.getName().isBlank()) {

            throw new IllegalArgumentException(
                    "Student name cannot be empty."
            );
        }

        if (student.getCourse() == null
                || student.getCourse().isBlank()) {

            throw new IllegalArgumentException(
                    "Student course cannot be empty."
            );
        }

        if (student.getEmail() == null
                || !EMAIL_PATTERN
                        .matcher(student.getEmail())
                        .matches()) {

            throw new IllegalArgumentException(
                    "Student email is invalid."
            );
        }
    }
}