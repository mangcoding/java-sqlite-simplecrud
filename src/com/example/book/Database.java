package com.example.book;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {

    private static final Path DB_PATH = Path.of("data", "books.db");

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(DB_PATH.getParent());
        } catch (java.io.IOException e) {
            throw new SQLException("Failed to create database directory", e);
        }
        return DriverManager.getConnection("jdbc:sqlite:" + DB_PATH);
    }

    public static void initSchema() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS books (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        title TEXT NOT NULL,
                        author TEXT NOT NULL,
                        published_year INTEGER
                    )
                    """);
        }
    }
}
