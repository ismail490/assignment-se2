# Booktracker Assignment 


## Project description


The goal of the assignment is to build a Java application that works with a SQLite database for Booktracker.  
The program allows Booktracker to manage data about users and their reading habits.

A command-line interface is used, since the assignment states that a full graphical interface is not required. :contentReference[oaicite:1]{index=1}

## Functionalities
The program provides the following functionalities:

1. Add a user to the database  
2. Show all reading habit data for a certain user  
3. Change the title of a book in the database  
4. Delete a record from the ReadingHabit table  
5. Show the mean age of the users  
6. Show the total number of users that have read pages from a specific book  
7. Show the total number of pages read by all users  
8. Show the total number of users that have read more than one book  
9. Add a column to the User table named `Name`  

These functionalities were implemented based on the assignment requirements. :contentReference[oaicite:2]{index=2}

## Technologies used
- Java
- SQLite
- JDBC
- Maven

## Project structure
```text
Booktracker_Assignment/
├── database/
│   └── booktracker.db
├── src/main/java/com/booktracker/
│   ├── Main.java
│   ├── DatabaseManager.java
│   ├── dao/
│   │   ├── BookDAO.java
│   │   ├── ReadingHabitDAO.java
│   │   └── StatisticsDAO.java
│   └── util/
│       └── InputHelper.java
├── pom.xml
└── README.md