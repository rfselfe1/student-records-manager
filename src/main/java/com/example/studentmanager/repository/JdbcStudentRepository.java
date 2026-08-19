package com.example.studentmanager.repository;

import com.example.studentmanager.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcStudentRepository implements StudentRepository {

    private final String url;
    private final String username;
    private final String password;

    public JdbcStudentRepository(
            String url,
            String username,
            String password) {

        this.url = url;
        this.username = username;
        this.password = password;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                url,
                username,
                password
        );
    }

    @Override
    public List<Student> findAll() {

        List<Student> students = new ArrayList<>();

        String sql =
                "SELECT id, name, email FROM students";

        try (
                Connection connection = getConnection();
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)
        ) {

            while (resultSet.next()) {

                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")
                );

                loadScores(connection, student);

                students.add(student);
            }

            return students;

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Could not read students from database",
                    ex
            );
        }
    }

    @Override
    public Optional<Student> findById(int id) {

        String sql =
                "SELECT id, name, email FROM students WHERE id = ?";

        try (
                Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Student student = new Student(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("email")
                    );

                    loadScores(connection, student);

                    return Optional.of(student);
                }

                return Optional.empty();
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Could not find student in database",
                    ex
            );
        }
    }

    private void loadScores(
            Connection connection,
            Student student) throws SQLException {

        String sql =
                "SELECT score FROM student_scores WHERE student_id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, student.getId());

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    student.addScore(
                            resultSet.getInt("score")
                    );
                }
            }
        }
    }

    @Override
    public void saveAll(List<Student> students) {

        String deleteScoresSql =
                "DELETE FROM student_scores";

        String deleteStudentsSql =
                "DELETE FROM students";

        String insertStudentSql =
                "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";

        String insertScoreSql =
                "INSERT INTO student_scores (student_id, score) VALUES (?, ?)";

        try (Connection connection = getConnection()) {

            connection.setAutoCommit(false);

            try (
                    Statement deleteStatement =
                            connection.createStatement();

                    PreparedStatement studentStatement =
                            connection.prepareStatement(insertStudentSql);

                    PreparedStatement scoreStatement =
                            connection.prepareStatement(insertScoreSql)
            ) {

                // Scores must be deleted first because of the foreign key.
                deleteStatement.executeUpdate(deleteScoresSql);
                deleteStatement.executeUpdate(deleteStudentsSql);

                for (Student student : students) {

                    studentStatement.setInt(
                            1,
                            student.getId()
                    );

                    studentStatement.setString(
                            2,
                            student.getName()
                    );

                    studentStatement.setString(
                            3,
                            student.getEmail()
                    );

                    studentStatement.addBatch();

                    for (Integer score : student.getScores()) {

                        scoreStatement.setInt(
                                1,
                                student.getId()
                        );

                        scoreStatement.setInt(
                                2,
                                score
                        );

                        scoreStatement.addBatch();
                    }
                }

                studentStatement.executeBatch();
                scoreStatement.executeBatch();

                connection.commit();

            } catch (SQLException ex) {

                connection.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Could not save students to database",
                    ex
            );
        }
    }
}