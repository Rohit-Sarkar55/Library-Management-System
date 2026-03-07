import com.airtribe.librarymanager.entities.Book;
import com.airtribe.librarymanager.entities.Patron;
import com.airtribe.librarymanager.exception.LibraryException;
import com.airtribe.librarymanager.factory.BookFactory;
import com.airtribe.librarymanager.factory.PatronFactory;
import com.airtribe.librarymanager.repository.BookRepository;
import com.airtribe.librarymanager.repository.PatronRepository;

import com.airtribe.librarymanager.repository.ReservationManager;
import com.airtribe.librarymanager.service.AuthorwiseRecommendation;
import com.airtribe.librarymanager.service.LibraryServiceImpl;
import com.airtribe.librarymanager.service.PatronNotification;
import com.airtribe.librarymanager.service.RecommendationService;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        BookRepository bookRepo = new BookRepository();
        PatronRepository patronRepo = new PatronRepository();
        ReservationManager reservationManager = new ReservationManager();


        try {

            LibraryServiceImpl libraryService =
                    new LibraryServiceImpl(bookRepo, patronRepo, reservationManager);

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

            Book b3 = BookFactory.createBook("Clean Architecture","Robert Martin","ISBN3",2017);
            Book b4 = BookFactory.createBook("Functional Design", "Robert Martin", "ISBN4", 2023);
            bookRepo.addBook(b1);
            bookRepo.addBook(b2);
            bookRepo.addBook(b3);
            bookRepo.addBook(b4);

            Patron patron = PatronFactory.createPatron("Rohit");
            Patron p2 = PatronFactory.createPatron("Rahul");
            patronRepo.addPatron(patron);

            libraryService.checkoutBook(patron.getId(), b1.getIsbn());

            PatronNotification notification =
                    new PatronNotification(p2);


            reservationManager.reserveBook(b1.getIsbn(), notification);

            libraryService.returnBook(patron.getId(), b1.getIsbn());


            RecommendationService recommendationService =
                    new RecommendationService(new AuthorwiseRecommendation());

            recommendationService.getRecommendations(patron, bookRepo.getAllBooks());





        }catch (LibraryException e){
            System.out.println(e.getMessage());
        }
    }
}