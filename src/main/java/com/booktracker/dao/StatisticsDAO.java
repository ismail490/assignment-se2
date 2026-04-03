package com.booktracker.dao;

import com.booktracker.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatisticsDAO {

    public void showMeanAge() {
        String sql = "SELECT AVG(age) AS meanAge FROM \"User\"";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                System.out.printf("Mean age of users: %.2f%n", resultSet.getDouble("meanAge"));
            }
        } catch (SQLException e) {
            System.out.println("Could not calculate mean age: " + e.getMessage());
        }
    }

    public void showUsersForSpecificBook(String bookTitle) {
        String sql = """
                SELECT COUNT(DISTINCT rh.userID) AS totalUsers
                FROM ReadingHabit rh
                JOIN Book b ON rh.bookID = b.bookID
                WHERE b.title = ?
                """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, bookTitle);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    System.out.println("Total users who read pages from that book: "
                            + resultSet.getInt("totalUsers"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not calculate users for book: " + e.getMessage());
        }
    }

    public void showTotalPagesRead() {
        String sql = "SELECT SUM(pagesRead) AS totalPages FROM ReadingHabit";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                System.out.println("Total pages read by all users: " + resultSet.getInt("totalPages"));
            }
        } catch (SQLException e) {
            System.out.println("Could not calculate total pages: " + e.getMessage());
        }
    }

    public void showUsersWhoReadMoreThanOneBook() {
        String sql = """
                SELECT COUNT(*) AS totalUsers
                FROM (
                    SELECT userID
                    FROM ReadingHabit
                    GROUP BY userID
                    HAVING COUNT(DISTINCT bookID) > 1
                ) AS result
                """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                System.out.println("Users who read more than one book: " + resultSet.getInt("totalUsers"));
            }
        } catch (SQLException e) {
            System.out.println("Could not calculate the result: " + e.getMessage());
        }
    }
}
