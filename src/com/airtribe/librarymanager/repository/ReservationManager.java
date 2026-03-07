package com.airtribe.librarymanager.repository;

import com.airtribe.librarymanager.service.Observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class ReservationManager {
    private static final Logger logger =
            Logger.getLogger(ReservationManager.class.getName());
    private Map<String, List<Observer>> reservationMap = new HashMap<>();

    public void reserveBook(String isbn, Observer observer){

        reservationMap
                .computeIfAbsent(isbn, k -> new ArrayList<>())
                .add(observer);

        logger.info("Reservation added for ISBN: " + isbn);
    }

    public void notifyObservers(String isbn){

        List<Observer> observers = reservationMap.get(isbn);

        if(observers != null){

            for(Observer observer : observers){
                observer.update("Book with ISBN " + isbn + " is now available!");
            }

            reservationMap.remove(isbn);
        }
    }
}
