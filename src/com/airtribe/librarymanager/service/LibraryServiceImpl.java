package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.constant.ExceptionMsgConstant;
import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;
import com.airtribe.librarymanager.exception.BookNotAvailable;
import com.airtribe.librarymanager.exception.BookNotFoundException;
import com.airtribe.librarymanager.exception.LibraryException;
import com.airtribe.librarymanager.exception.PatronNotFoundException;
import com.airtribe.librarymanager.repository.BookRepository;
import com.airtribe.librarymanager.repository.PatronRepository;
import com.airtribe.librarymanager.repository.ReservationManager;

import java.util.logging.Logger;

public class LibraryServiceImpl implements LibraryService{

    private static final Logger logger =
            Logger.getLogger(LibraryService.class.getName());

    private BookRepository bookRepository;
    private PatronRepository patronRepository;
    private ReservationManager reservationManager;

    public LibraryServiceImpl(BookRepository bookRepository, PatronRepository patronRepository, ReservationManager reservationManager) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.reservationManager = reservationManager;
    }

    @Override
    public void checkoutBook(int patronId, String isbn) throws LibraryException {
        Patron patron = this.patronRepository.getPatron(patronId);
        if(patron == null) {
            throw new PatronNotFoundException(ExceptionMsgConstant.PATRON_NOT_PRESENT);
        }
        Book book = this.bookRepository.findByISBN(isbn);
        if(book == null){
            throw new BookNotFoundException(ExceptionMsgConstant.BOOK_NOT_FOUND);
        }
        if(!book.isAvailable()){
            throw new BookNotAvailable(ExceptionMsgConstant.BOOK_NOT_AVAILABLE);
        }

        book.setAvailable(false);
        patron.borrowBook(book);
        logger.info("Book : " + book.getTitle() + " checked out by : "+ patron.getName());
    }

    @Override
    public void returnBook(int patronId, String isbn) throws LibraryException {
        Patron patron = this.patronRepository.getPatron(patronId);
        Book book = this.bookRepository.findByISBN(isbn);
        if(patron == null) {
            throw new PatronNotFoundException(ExceptionMsgConstant.PATRON_NOT_PRESENT);
        }
        if(book == null){
            throw new BookNotFoundException(ExceptionMsgConstant.BOOK_NOT_FOUND);
        }
        book.setAvailable(true);
        patron.returnBook(book);
        reservationManager.notifyObservers(book.getIsbn());
        logger.info("Book : " + book.getTitle() + " returned by : " +patron.getName());
    }
}
