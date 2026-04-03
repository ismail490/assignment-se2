package com.booktracker;

import com.booktracker.dao.BookDAO;
import com.booktracker.dao.ReadingHabitDAO;
import com.booktracker.dao.StatisticsDAO;
import com.booktracker.dao.UserDAO;
import com.booktracker.util.InputHelper;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();

        UserDAO userDAO = new UserDAO();
        BookDAO bookDAO = new BookDAO();
        ReadingHabitDAO readingHabitDAO = new ReadingHabitDAO();
        StatisticsDAO statisticsDAO = new StatisticsDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                int choice = InputHelper.readInt(scanner, "Choose an option: ");

                switch (choice) {
                    case 1 -> {
                        int userId = InputHelper.readInt(scanner, "Enter user ID: ");
                        int age = InputHelper.readInt(scanner, "Enter age: ");
                        String gender = InputHelper.readText(scanner, "Enter gender (m/f): ");
                        String name = null;

                        if (userDAO.hasNameColumn()) {
                            name = InputHelper.readText(scanner, "Enter name: ");
                        }

                        userDAO.addUser(userId, age, gender, name);
                    }
                    case 2 -> {
                        int userId = InputHelper.readInt(scanner, "Enter user ID: ");
                        userDAO.showReadingHabitsForUser(userId);
                    }
                    case 3 -> {
                        String oldTitle = InputHelper.readText(scanner, "Enter the current book title exactly: ");
                        String newTitle = InputHelper.readText(scanner, "Enter the new title: ");
                        bookDAO.updateBookTitle(oldTitle, newTitle);
                    }
                    case 4 -> {
                        int habitId = InputHelper.readInt(scanner, "Enter habit ID to delete: ");
                        readingHabitDAO.deleteReadingHabit(habitId);
                    }
                    case 5 -> statisticsDAO.showMeanAge();
                    case 6 -> {
                        String bookTitle = InputHelper.readText(scanner, "Enter the book title exactly: ");
                        statisticsDAO.showUsersForSpecificBook(bookTitle);
                    }
                    case 7 -> statisticsDAO.showTotalPagesRead();
                    case 8 -> statisticsDAO.showUsersWhoReadMoreThanOneBook();
                    case 9 -> userDAO.addNameColumn();
                    case 10 -> bookDAO.listBooks();
                    case 0 -> {
                        running = false;
                        System.out.println("Goodbye.");
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }

                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println("=== Booktracker Menu ===");
        System.out.println("1. Add a user");
        System.out.println("2. Show all reading habit data for a certain user");
        System.out.println("3. Change the title of a book");
        System.out.println("4. Delete a record from ReadingHabit");
        System.out.println("5. Show the mean age of users");
        System.out.println("6. Show total number of users that read pages from a specific book");
        System.out.println("7. Show total number of pages read by all users");
        System.out.println("8. Show total number of users that read more than one book");
        System.out.println("9. Add Name column to User table");
        System.out.println("10. List all books");
        System.out.println("0. Exit");
    }
}
