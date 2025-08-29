package com.example.library.models;

public class Book {
    public int id;
    public String title;
    public String author;
    public String genre;
    public int totalCopies;
    public int availableCopies;

    public Book(int id, String title, String author, String genre, int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }
}
