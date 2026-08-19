package com.example.studentmanager.service;

import com.example.studentmanager.model.Student;
import com.example.studentmanager.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.mockito.Mockito.verify;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceMockitoTest {

    @Mock
    StudentRepository repository;

    @Test
    void getAllStudents_returnsStudentsFromRepository() {

        Student student =
                new Student(1, "Ada", "ada@example.com");

        when(repository.findAll())
                .thenReturn(List.of(student));

        StudentService service =
                new StudentService(repository);

        List<Student> result =
                service.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Ada", result.get(0).getName());
    }
    @Test
void addStudent_savesStudentToRepository() {

    Student student =
            new Student(1, "Ada", "ada@example.com");

    when(repository.findById(1))
            .thenReturn(java.util.Optional.empty());

    when(repository.findAll())
            .thenReturn(List.of());

    StudentService service =
            new StudentService(repository);

    service.addStudent(student);

    verify(repository).saveAll(
            org.mockito.ArgumentMatchers.anyList()
    );
}
}

