package com.example.library.dao;

import com.example.library.Database;
import com.example.library.models.TransactionRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {

    public void issue(int bookId, int memberId, String issueDate, String dueDate) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO transactions(book_id, member_id, issue_date, due_date, status) VALUES (?, ?, ?, ?, 'issued')"
             )) {
            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            ps.setString(3, issueDate);
            ps.setString(4, dueDate);
            ps.executeUpdate();
        }
    }

    public void doReturn(int txId, String returnDate) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE transactions SET status='returned', return_date=? WHERE id=?"
             )) {
            ps.setString(1, returnDate);
            ps.setInt(2, txId);
            ps.executeUpdate();
        }
    }

    public List<TransactionRecord> listAll() throws SQLException {
        List<TransactionRecord> result = new ArrayList<>();
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM transactions ORDER BY id DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }

    public List<TransactionRecord> listIssued() throws SQLException {
        List<TransactionRecord> result = new ArrayList<>();
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM transactions WHERE status='issued' ORDER BY id DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) result.add(map(rs));
        }
        return result;
    }

    private TransactionRecord map(ResultSet rs) throws SQLException {
        return new TransactionRecord(
                rs.getInt("id"),
                rs.getInt("book_id"),
                rs.getInt("member_id"),
                rs.getString("issue_date"),
                rs.getString("due_date"),
                rs.getString("return_date"),
                rs.getString("status")
        );
    }
}
