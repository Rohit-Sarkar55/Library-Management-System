package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class AuthorwiseRecommendation implements RecommendationStrategy{

    private static final Logger logger =
            Logger.getLogger(AuthorwiseRecommendation.class.getName());

    @Override
    public List<Book> recommend(Patron patron, List<Book> books) {

        Set<Book> bookRecommendations = new HashSet<>();
        patron.getHistory().forEach( borrowedBook->{

            books.stream().filter(Book::isAvailable)
                    .filter(book -> book.getAuthor().equals(borrowedBook.getAuthor()))
                    .filter(book-> !book.getTitle().equals(borrowedBook.getTitle()))
                    .forEach(bookRecommendations::add);
        });


        List<Book>recommendationList = bookRecommendations.stream().toList();

        logger.info("Some Recommendations for "+ patron.getName());
        recommendationList.forEach(System.out::println);
        return  recommendationList;
    }
}
