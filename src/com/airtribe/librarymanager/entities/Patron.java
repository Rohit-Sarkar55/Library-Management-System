package com.airtribe.librarymanager.entities;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private static int idGenerator = 0;
    private int id;
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();
    private List<Book> history = new ArrayList<>();

    public Patron( String name) {
        this.id = ++idGenerator;
        this.name = name;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        history.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public List<Book> getHistory() {
        return history;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}
