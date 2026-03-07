package com.airtribe.librarymanager.repository;

import com.airtribe.librarymanager.entities.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookRepository {

    private Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn) {
        books.remove(isbn);
    }

    public Book findByISBN(String isbn) {
        return books.getOrDefault(isbn, null);
    }

    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();

        for(Book book : books.values()){
            if(book.getTitle().toLowerCase().contains(title.toLowerCase()))
                result.add(book);
        }

        return result;
    }

    public List<Book> searchByAuthor(String author){
        List<Book> result =  new ArrayList<>();

        books.forEach((isbn, book)->{
            if(book.getAuthor().equals(author)){
                result.add(book);
            }
        });
        return result;
    }

    public List<Book> getAllBooks(){
        return books.values().stream().toList();
    }
}
