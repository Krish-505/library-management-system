package com.example.library.models;

public class TransactionRecord {
    public int id;
    public int bookId;
    public int memberId;
    public String issueDate;
    public String dueDate;
    public String returnDate;
    public String status;

    public TransactionRecord(int id, int bookId, int memberId, String issueDate, String dueDate, String returnDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }
}
