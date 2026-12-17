package com.bookhub.model;

public class Book {
    private final Long id;
    private final String isbn;
    private final String title;
    private final String author;
    private final String category;
    private final int availableCopies;

    public Book(Long id, String isbn, String title, String author, String category, int availableCopies) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.availableCopies = availableCopies;
    }

    public Long getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getAvailableCopies() { return availableCopies; }
}