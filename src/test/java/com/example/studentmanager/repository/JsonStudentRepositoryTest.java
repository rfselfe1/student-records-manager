package com.example.studentmanager.repository;

import com.example.studentmanager.model.Student;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonStudentRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    void saveAndLoadStudents_worksCorrectly() {

        Path file = tempDir.resolve("students.json");

        JsonStudentRepository repository =
                new JsonStudentRepository(file);

        Student student =
                new Student(1, "Ada", "ada@example.com");

        repository.saveAll(List.of(student));

        List<Student> students = repository.findAll();

        assertEquals(1, students.size());
        assertEquals("Ada", students.get(0).getName());
        assertEquals("ada@example.com", students.get(0).getEmail());
    }

    @Test
    void findById_existingStudent_returnsStudent() {

        Path file = tempDir.resolve("students.json");

        JsonStudentRepository repository =
                new JsonStudentRepository(file);

        repository.saveAll(
                List.of(
                        new Student(1, "Ada", "ada@example.com")
                )
        );

        assertTrue(repository.findById(1).isPresent());
    }

    @Test
    void findById_missingStudent_returnsEmpty() {

        Path file = tempDir.resolve("students.json");

        JsonStudentRepository repository =
                new JsonStudentRepository(file);

        assertTrue(repository.findById(999).isEmpty());
    }
}