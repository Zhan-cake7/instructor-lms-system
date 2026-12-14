
package com.lms.repository;

import com.lms.model.Instructor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgreSQLInstructorRepository implements InstructorRepository {

    @Override
    public void save(Instructor instructor) {
        String sql = "INSERT INTO instructors " +
                "(id, first_name, last_name, email, department) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, instructor.getId());
            statement.setString(2, instructor.getFirstName());
            statement.setString(3, instructor.getLastName());
            statement.setString(4, instructor.getEmail());
            statement.setString(5, instructor.getDepartment());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error saving instructor", e);
        }
    }

    @Override
    public List<Instructor> findAll() {
        List<Instructor> instructors = new ArrayList<>();
        String sql = "SELECT * FROM instructors";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                instructors.add(mapInstructor(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding instructors", e);
        }

        return instructors;
    }

    @Override
    public Optional<Instructor> findById(String id) {
        String sql = "SELECT * FROM instructors WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapInstructor(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding instructor", e);
        }

        return Optional.empty();
    }

    @Override
    public void update(Instructor instructor) {
        String sql = "UPDATE instructors SET first_name = ?, " +
                "last_name = ?, email = ?, department = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, instructor.getFirstName());
            statement.setString(2, instructor.getLastName());
            statement.setString(3, instructor.getEmail());
            statement.setString(4, instructor.getDepartment());
            statement.setString(5, instructor.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating instructor", e);
        }
    }

    @Override
    public void deleteById(String id) {
        String sql = "DELETE FROM instructors WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting instructor", e);
        }
    }

    private Instructor mapInstructor(ResultSet result) throws SQLException {
        return new Instructor(
                result.getString("id"),
                result.getString("first_name"),
                result.getString("last_name"),
                result.getString("email"),
                result.getString("department")
        );
    }
}
