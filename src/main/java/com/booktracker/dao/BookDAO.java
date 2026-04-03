package com.booktracker.dao;

import com.booktracker.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDAO {

    public void updateBookTitle(String oldTitle, String newTitle) {
        String sql = "UPDATE Book SET title = ? WHERE title = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, newTitle);
            statement.setString(2, oldTitle);

            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Book title updated successfully.");
            } else {
                System.out.println("No book found with that title.");
            }
        } catch (SQLException e) {
            System.out.println("Could not update book title: " + e.getMessage());
        }
    }

    public void listBooks() {
        String sql = "SELECT bookID, title FROM Book ORDER BY title";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\nAvailable books");
            System.out.println("----------------------------------------");
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("bookID") + " - " + resultSet.getString("title"));
            }
            System.out.println("----------------------------------------");
        } catch (SQLException e) {
            System.out.println("Could not list books: " + e.getMessage());
        }
    }
}
