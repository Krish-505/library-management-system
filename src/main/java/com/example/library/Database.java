
package com.example.library;

import java.sql.*;

public class Database {
    private static final String DB_URL = "jdbc:sqlite:library.db";

    static {
        init();
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private static void init() {
        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS books (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "title TEXT NOT NULL," +
                    "author TEXT NOT NULL," +
                    "genre TEXT," +
                    "total_copies INTEGER NOT NULL DEFAULT 1," +
                    "available_copies INTEGER NOT NULL DEFAULT 1" +
                    ");");

            st.execute("CREATE TABLE IF NOT EXISTS members (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "email TEXT UNIQUE" +
                    ");");

            st.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "book_id INTEGER NOT NULL," +
                    "member_id INTEGER NOT NULL," +
                    "issue_date TEXT NOT NULL," +
                    "due_date TEXT NOT NULL," +
                    "return_date TEXT," +
                    "status TEXT NOT NULL DEFAULT 'issued'," +
                    "FOREIGN KEY(book_id) REFERENCES books(id)," +
                    "FOREIGN KEY(member_id) REFERENCES members(id)" +
                    ");");

        } catch (SQLException e) {
            throw new RuntimeException("DB init failed: " + e.getMessage(), e);
        }
    }
}
