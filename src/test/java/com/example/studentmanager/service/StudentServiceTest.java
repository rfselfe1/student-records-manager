package com.example.studentmanager.service;

import com.example.studentmanager.exception.StudentNotFoundException;
import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.InMemoryStudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(
                new InMemoryStudentRepository()
        );
    }

    @Test
    void addStudent_validStudent_isStored() {

        service.addStudent(
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        "Java"
                )
        );

        assertEquals(
                1,
                service.getAllStudents().size()
        );
    }

    @Test
    void findById_existingStudent_returnsStudent() {

        service.addStudent(
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        "Java"
                )
        );

        Student student = service.findById(1);

        assertEquals("Ada", student.getName());
    }

    @Test
    void findById_missingStudent_throwsException() {

        assertThrows(
                StudentNotFoundException.class,
                () -> service.findById(99)
        );
    }

    @Test
    void updateStudent_existingStudent_isUpdated() {

        service.addStudent(
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        "Java"
                )
        );

        service.updateStudent(
                new Student(
                        1,
                        "Ada Lovelace",
                        "ada.lovelace@example.com",
                        "Software Development"
                )
        );

        Student updated = service.findById(1);

        assertEquals(
                "Ada Lovelace",
                updated.getName()
        );

        assertEquals(
                "Software Development",
                updated.getCourse()
        );
    }

    @Test
    void deleteStudent_existingStudent_isRemoved() {

        service.addStudent(
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        "Java"
                )
        );

        service.deleteStudent(1);

        assertTrue(
                service.getAllStudents().isEmpty()
        );
    }

    @Test
    void addStudent_invalidEmail_throwsException() {

        Student student =
                new Student(
                        1,
                        "Ada",
                        "invalid-email",
                        "Java"
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStudent(student)
        );
    }

    @Test
    void addStudent_duplicateId_throwsException() {

        service.addStudent(
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        "Java"
                )
        );

        Student duplicate =
                new Student(
                        1,
                        "Alan",
                        "alan@example.com",
                        "SQL"
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStudent(duplicate)
        );
    }

    @Test
    void addStudent_emptyCourse_throwsException() {

        Student student =
                new Student(
                        1,
                        "Ada",
                        "ada@example.com",
                        ""
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStudent(student)
        );
    }
}