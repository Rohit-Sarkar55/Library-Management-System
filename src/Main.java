import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;
import com.airtribe.librarymanager.exception.LibraryException;
import com.airtribe.librarymanager.factory.BookFactory;
import com.airtribe.librarymanager.repository.BookRepository;
import com.airtribe.librarymanager.repository.PatronRepository;

import com.airtribe.librarymanager.service.LibraryServiceImpl;


public class Main {
    public static void main(String[] args) {
        BookRepository bookRepo = new BookRepository();
        PatronRepository patronRepo = new PatronRepository();


        try {

            LibraryServiceImpl libraryService =
                    new LibraryServiceImpl(bookRepo, patronRepo);

            Book b1 = BookFactory.createBook(
                    "Clean Code",
                    "Robert Martin",
                    "ISBN1",
                    2008
            );

            Book b2 = BookFactory.createBook(
                    "Effective Java",
                    "Joshua Bloch",
                    "ISBN2",
                    2017
            );

            bookRepo.addBook(b1);
            bookRepo.addBook(b2);

            Patron patron = new Patron("Rohit");
            patronRepo.addPatron(patron);

            libraryService.checkoutBook(patron.getId(), "ISBN1");
            libraryService.returnBook(patron.getId(), "ISBN1");
            libraryService.checkoutBook(patron.getId(), "is253");

        }catch (LibraryException e){
            System.out.println(e.getMessage());
        }
    }
}