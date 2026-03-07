package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;

import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(Patron patron, List<Book> books);
}
