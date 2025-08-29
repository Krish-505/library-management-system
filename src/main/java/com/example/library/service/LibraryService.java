package com.example.library.service;

import com.example.library.dao.BookDao;
import com.example.library.dao.MemberDao;
import com.example.library.dao.TransactionDao;
import com.example.library.models.Book;
import com.example.library.models.Member;
import com.example.library.models.TransactionRecord;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class LibraryService {
    private final BookDao bookDao = new BookDao();
    private final MemberDao memberDao = new MemberDao();
    private final TransactionDao txDao = new TransactionDao();

    public void addBook(String title, String author, String genre, int total) throws SQLException {
        bookDao.add(title, author, genre, total);
    }

    public List<Book> listBooks() throws SQLException {
        return bookDao.list();
    }

    public List<Book> searchBooks(String q) throws SQLException {
        return bookDao.search(q);
    }

    public void addMember(String name, String email) throws SQLException {
        memberDao.add(name, email);
    }

    public List<Member> listMembers() throws SQLException {
        return memberDao.list();
    }

    public void issueBook(int bookId, int memberId) throws SQLException {
        var book = bookDao.findById(bookId);
        if (book == null) throw new SQLException("Book not found");
        if (book.availableCopies <= 0) throw new SQLException("Book not available");

        LocalDate issue = LocalDate.now();
        LocalDate due = issue.plusDays(14);
        txDao.issue(bookId, memberId, issue.toString(), due.toString());
        bookDao.updateCounts(bookId, book.totalCopies, book.availableCopies - 1);
    }

    public void returnBook(int txId, int bookId) throws SQLException {
        var book = bookDao.findById(bookId);
        if (book == null) throw new SQLException("Book not found");

        txDao.doReturn(txId, LocalDate.now().toString());
        bookDao.updateCounts(bookId, book.totalCopies, book.availableCopies + 1);
    }

    public List<TransactionRecord> issued() throws SQLException {
        return txDao.listIssued();
    }

    public List<TransactionRecord> history() throws SQLException {
        return txDao.listAll();
    }
}
