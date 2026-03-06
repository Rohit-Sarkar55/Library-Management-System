package com.airtribe.librarymanager.exception;

public class BookNotFoundException extends LibraryException{
    public BookNotFoundException(String msg){
        super(msg);
    }
}
