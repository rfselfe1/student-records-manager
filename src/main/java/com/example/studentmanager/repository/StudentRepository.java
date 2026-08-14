package com.example.studentmanager.repository;

import com.example.studentmanager.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    List<Student> findAll();

    Optional<Student> findById(int id);

    void saveAll(List<Student> students);
}