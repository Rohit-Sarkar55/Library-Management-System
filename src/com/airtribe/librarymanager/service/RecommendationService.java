package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;

import java.util.List;

public class RecommendationService {
    private RecommendationStrategy strategy;

    public RecommendationService(RecommendationStrategy strategy){
        this.strategy = strategy;
    }

    public List<Book> getRecommendations(Patron patron, List<Book> books){
        return strategy.recommend(patron, books);
    }
}
