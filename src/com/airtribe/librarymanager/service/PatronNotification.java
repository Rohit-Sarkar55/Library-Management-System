package com.airtribe.librarymanager.service;

import com.airtribe.librarymanager.entities.Patron;

import java.util.logging.Logger;

public class PatronNotification implements Observer{

    private static final Logger logger =
            Logger.getLogger(PatronNotification.class.getName());

    private Patron patron;

    public PatronNotification(Patron patron){
        this.patron = patron;
    }

    @Override
    public void update(String msg) {
        logger.info("Notification for "+ patron.getName() + " : "+msg);
    }
}
