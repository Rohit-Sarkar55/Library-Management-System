package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.exception.LibraryException;

public interface LibraryService {
    void checkoutBook(int patronId, String isbn) throws LibraryException;
    void returnBook(int patronId, String isbn) throws LibraryException;
}
