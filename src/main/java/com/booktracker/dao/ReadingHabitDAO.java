package com.booktracker.dao;

import com.booktracker.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ReadingHabitDAO {

    public void deleteReadingHabit(int habitId) {
        String sql = "DELETE FROM ReadingHabit WHERE habitID = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, habitId);
            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Reading habit deleted successfully.");
            } else {
                System.out.println("No reading habit found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not delete reading habit: " + e.getMessage());
        }
    }
}
