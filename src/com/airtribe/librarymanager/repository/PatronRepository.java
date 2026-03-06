package com.airtribe.librarymanager.repository;

import com.airtribe.librarymanager.entities.Patron;

import java.util.HashMap;
import java.util.Map;

public class PatronRepository {
    private Map<Integer, Patron> patrons = new HashMap<>();

    public void addPatron(Patron patron){
        patrons.put(patron.getId(), patron);
    }

    public Patron getPatron(int id){
        return patrons.get(id);
    }
}
