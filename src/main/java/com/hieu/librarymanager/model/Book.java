package com.hieu.librarymanager.model;

import java.math.BigDecimal;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private BigDecimal price;

    // Constructors, Getters, Setters
    public Book(String title, String author, int publishedYear, BigDecimal price) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    public Book(int id, String title, String author, int publishedYear, BigDecimal price) {
        this(title, author, publishedYear, price);
        this.id = id;
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getPublishedYear() {
        return publishedYear;
    }
    public BigDecimal getPrice() {
        return price;
    }
}