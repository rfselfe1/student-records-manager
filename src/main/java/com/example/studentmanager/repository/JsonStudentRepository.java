package com.example.studentmanager.repository;

import com.example.studentmanager.model.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JsonStudentRepository implements StudentRepository {

    private final Path filePath;
    private final ObjectMapper mapper = new ObjectMapper();

    public JsonStudentRepository(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Student> findAll() {

        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }

        try {
            return mapper.readValue(
                filePath.toFile(),
                new TypeReference<List<Student>>() {}
            );
        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not read student data", ex
            );
        }
    }

    @Override
    public Optional<Student> findById(int id) {
        return findAll()
            .stream()
            .filter(student -> student.getId() == id)
            .findFirst();
    }

    @Override
    public void saveAll(List<Student> students) {

        try {
            mapper.writerWithDefaultPrettyPrinter()
                .writeValue(filePath.toFile(), students);

        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not save student data", ex
            );
        }
    }
}
