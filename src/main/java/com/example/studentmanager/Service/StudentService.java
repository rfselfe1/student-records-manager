package com.example.studentmanager.service;

import com.example.studentmanager.exception.StudentNotFoundException;
import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;
import java.util.Comparator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student findById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void addStudent(Student student) {
        validateStudent(student);

        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException(
                    "A student with this ID already exists."
            );
        }

        List<Student> students =
                new ArrayList<>(repository.findAll());

        students.add(student);
        repository.saveAll(students);
    }

    public void updateStudent(Student student) {
        validateStudent(student);

        List<Student> students =
                new ArrayList<>(repository.findAll());

        boolean updated = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                updated = true;
                break;
            }
        }

        if (!updated) {
            throw new StudentNotFoundException(student.getId());
        }

        repository.saveAll(students);
    }

    public void deleteStudent(int id) {

        List<Student> students =
                new ArrayList<>(repository.findAll());

        boolean removed =
                students.removeIf(student -> student.getId() == id);

        if (!removed) {
            throw new StudentNotFoundException(id);
        }

        repository.saveAll(students);
    }

    public List<Student> searchStudents(String query) {

    String search = query.toLowerCase();

    return repository.findAll()
            .stream()
            .filter(student ->
                    student.getName().toLowerCase().contains(search)
                    ||
                    student.getEmail().toLowerCase().contains(search)
            )
            .toList();
}

public List<Student> getStudentsSortedById() {

    return repository.findAll()
            .stream()
            .sorted(Comparator.comparingInt(Student::getId))
            .toList();
}

public List<Student> getStudentsSortedByName() {

    return repository.findAll()
            .stream()
            .sorted(Comparator.comparing(Student::getName))
            .toList();
}


    private void validateStudent(Student student) {

        if (student.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be greater than zero."
            );
        }

        if (student.getName() == null ||
                student.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty."
            );
        }

        if (student.getEmail() == null ||
                !student.getEmail().contains("@")) {
            throw new IllegalArgumentException(
                    "Student email is invalid."
            );
        }
    }
}