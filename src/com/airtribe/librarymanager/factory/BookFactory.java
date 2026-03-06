package com.airtribe.librarymanager.factory;

import com.airtribe.librarymanager.entities.Book;

public class BookFactory {
    public static Book createBook(String title, String author, String isbn, int publicationYear){
        return new Book(title,author, isbn, publicationYear);
    }
}
