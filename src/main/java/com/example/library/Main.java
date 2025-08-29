package com.example.library;

import com.example.library.models.Book;
import com.example.library.models.Member;
import com.example.library.models.TransactionRecord;
import com.example.library.service.LibraryService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final LibraryService service = new LibraryService();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Library Management System (Java + SQLite) ===");
        loop();
    }

    private static void loop() {
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Add Book");
            System.out.println("2) List Books");
            System.out.println("3) Search Books");
            System.out.println("4) Add Member");
            System.out.println("5) List Members");
            System.out.println("6) Issue Book");
            System.out.println("7) Return Book");
            System.out.println("8) View Issued");
            System.out.println("9) View History");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addBook();
                    case "2" -> listBooks();
                    case "3" -> searchBooks();
                    case "4" -> addMember();
                    case "5" -> listMembers();
                    case "6" -> issueBook();
                    case "7" -> returnBook();
                    case "8" -> viewIssued();
                    case "9" -> viewHistory();
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected: " + e.getMessage());
            }
        }
    }

    private static void addBook() throws SQLException {
        System.out.print("Title: ");
        String title = in.nextLine();
        System.out.print("Author: ");
        String author = in.nextLine();
        System.out.print("Genre: ");
        String genre = in.nextLine();
        System.out.print("Total copies: ");
        int total = Integer.parseInt(in.nextLine());
        service.addBook(title, author, genre, total);
        System.out.println("Book added.");
    }

    private static void listBooks() throws SQLException {
        List<Book> books = service.listBooks();
        System.out.printf("%-4s %-30s %-20s %-8s %-6s%n", "ID", "Title", "Author", "Avail", "Total");
        for (Book b : books) {
            System.out.printf("%-4d %-30s %-20s %-8d %-6d%n", b.id, b.title, b.author, b.availableCopies, b.totalCopies);
        }
    }

    private static void searchBooks() throws SQLException {
        System.out.print("Keyword: ");
        String q = in.nextLine();
        List<Book> books = service.searchBooks(q);
        for (Book b : books) {
            System.out.printf("%d - %s by %s (%s) [%d/%d]%n", b.id, b.title, b.author, b.genre, b.availableCopies, b.totalCopies);
        }
    }

    private static void addMember() throws SQLException {
        System.out.print("Name: ");
        String name = in.nextLine();
        System.out.print("Email: ");
        String email = in.nextLine();
        service.addMember(name, email);
        System.out.println("Member added.");
    }

    private static void listMembers() throws SQLException {
        List<Member> members = service.listMembers();
        System.out.printf("%-4s %-20s %-30s%n", "ID", "Name", "Email");
        for (Member m : members) {
            System.out.printf("%-4d %-20s %-30s%n", m.id, m.name, m.email);
        }
    }

    private static void issueBook() throws SQLException {
        System.out.print("Book ID: ");
        int bookId = Integer.parseInt(in.nextLine());
        System.out.print("Member ID: ");
        int memberId = Integer.parseInt(in.nextLine());
        service.issueBook(bookId, memberId);
        System.out.println("Book issued for 14 days.");
    }

    private static void returnBook() throws SQLException {
        System.out.print("Transaction ID: ");
        int txId = Integer.parseInt(in.nextLine());
        System.out.print("Book ID: ");
        int bookId = Integer.parseInt(in.nextLine());
        service.returnBook(txId, bookId);
        System.out.println("Book returned.");
    }

    private static void viewIssued() throws SQLException {
        List<TransactionRecord> list = service.issued();
        System.out.printf("%-4s %-6s %-8s %-12s %-12s %-10s%n", "ID", "Book", "Member", "Issue", "Due", "Status");
        for (TransactionRecord t : list) {
            System.out.printf("%-4d %-6d %-8d %-12s %-12s %-10s%n", t.id, t.bookId, t.memberId, t.issueDate, t.dueDate, t.status);
        }
    }

    private static void viewHistory() throws SQLException {
        List<TransactionRecord> list = service.history();
        System.out.printf("%-4s %-6s %-8s %-12s %-12s %-12s %-10s%n", "ID", "Book", "Member", "Issue", "Due", "Return", "Status");
        for (TransactionRecord t : list) {
            System.out.printf("%-4d %-6d %-8d %-12s %-12s %-12s %-10s%n", t.id, t.bookId, t.memberId, t.issueDate, t.dueDate, 
                              t.returnDate == null ? "-" : t.returnDate, t.status);
        }
    }
}
