package com.example.studentmanager.model;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Student {

    private int id;
    private String name;
    private String email;
    private String course;
    private List<Integer> scores = new ArrayList<>();

    public Student() {
    }

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Student(
            int id,
            String name,
            String email,
            String course) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public Student(
            int id,
            String name,
            String email,
            List<Integer> scores) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.scores = new ArrayList<>(scores);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public List<Integer> getScores() {
        return scores;
    }

    public void setScores(List<Integer> scores) {
        this.scores = new ArrayList<>(scores);
    }

    public void addScore(int score) {

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and 100."
            );
        }

        scores.add(score);
    }

    @JsonIgnore
    public double getAverageScore() {

        if (scores.isEmpty()) {
            return 0.0;
        }

        return scores.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    @Override
    public String toString() {
        return id + " | "
                + name + " | "
                + email + " | "
                + course + " | Average: "
                + getAverageScore();
    }
}