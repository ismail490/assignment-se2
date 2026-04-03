package com.booktracker.dao;

import com.booktracker.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public boolean hasNameColumn() {
        String sql = "PRAGMA table_info(\"User\")";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                if ("Name".equalsIgnoreCase(resultSet.getString("name"))) {
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not check User table columns: " + e.getMessage());
        }

        return false;
    }

    public void addNameColumn() {
        if (hasNameColumn()) {
            System.out.println("The Name column already exists.");
            return;
        }

        String sql = "ALTER TABLE \"User\" ADD COLUMN Name TEXT";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
            System.out.println("Name column added successfully.");
        } catch (SQLException e) {
            System.out.println("Could not add Name column: " + e.getMessage());
        }
    }

    public void addUser(int userId, int age, String gender, String name) {
        boolean hasName = hasNameColumn();
        String sql = hasName
                ? "INSERT INTO \"User\" (userID, age, gender, Name) VALUES (?, ?, ?, ?)"
                : "INSERT INTO \"User\" (userID, age, gender) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setInt(2, age);
            statement.setString(3, gender);

            if (hasName) {
                statement.setString(4, name == null || name.isBlank() ? null : name);
            }

            int rows = statement.executeUpdate();
            System.out.println(rows > 0 ? "User added successfully." : "No user was added.");
        } catch (SQLException e) {
            System.out.println("Could not add user: " + e.getMessage());
        }
    }

    public void showReadingHabitsForUser(int userId) {
        boolean hasName = hasNameColumn();
        String sql = hasName
                ? """
                SELECT u.userID, u.age, u.gender, u.Name, b.title, rh.pagesRead, rh.submissionMoment
                FROM "User" u
                JOIN ReadingHabit rh ON u.userID = rh.userID
                JOIN Book b ON rh.bookID = b.bookID
                WHERE u.userID = ?
                ORDER BY rh.habitID
                """
                : """
                SELECT u.userID, u.age, u.gender, b.title, rh.pagesRead, rh.submissionMoment
                FROM "User" u
                JOIN ReadingHabit rh ON u.userID = rh.userID
                JOIN Book b ON rh.bookID = b.bookID
                WHERE u.userID = ?
                ORDER BY rh.habitID
                """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                boolean found = false;

                while (resultSet.next()) {
                    if (!found) {
                        System.out.println("\nReading habits for user " + resultSet.getInt("userID"));
                        System.out.println("Age: " + resultSet.getInt("age"));
                        System.out.println("Gender: " + resultSet.getString("gender"));
                        if (hasName) {
                            System.out.println("Name: " + resultSet.getString("Name"));
                        }
                        System.out.println("----------------------------------------");
                        found = true;
                    }

                    System.out.println("Book: " + resultSet.getString("title"));
                    System.out.println("Pages read: " + resultSet.getInt("pagesRead"));
                    System.out.println("Submission moment: " + resultSet.getString("submissionMoment"));
                    System.out.println("----------------------------------------");
                }

                if (!found) {
                    System.out.println("No reading habit data found for user ID " + userId + ".");
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not fetch reading habit data: " + e.getMessage());
        }
    }
}
