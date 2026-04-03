package com.booktracker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:database/booktracker.db";

    private DatabaseManager() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        String createUserTable = """
                CREATE TABLE IF NOT EXISTS "User" (
                    userID INTEGER PRIMARY KEY,
                    age INTEGER NOT NULL,
                    gender TEXT NOT NULL
                );
                """;

        String createBookTable = """
                CREATE TABLE IF NOT EXISTS Book (
                    bookID INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL UNIQUE
                );
                """;

        String createReadingHabitTable = """
                CREATE TABLE IF NOT EXISTS ReadingHabit (
                    habitID INTEGER PRIMARY KEY,
                    userID INTEGER NOT NULL,
                    bookID INTEGER NOT NULL,
                    pagesRead INTEGER NOT NULL,
                    submissionMoment TEXT NOT NULL,
                    FOREIGN KEY (userID) REFERENCES "User"(userID),
                    FOREIGN KEY (bookID) REFERENCES Book(bookID)
                );
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON;");
            statement.execute(createUserTable);
            statement.execute(createBookTable);
            statement.execute(createReadingHabitTable);
        } catch (SQLException e) {
            System.out.println("Could not initialize database: " + e.getMessage());
        }
    }
}
