package com.airtribe.librarymanager.factory;

import com.airtribe.librarymanager.entities.Patron;

public class PatronFactory {
    public static Patron createPatron(String name) {
        return new Patron(name);
    }
}
