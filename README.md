# Library Management System (Java)

## Overview

This project implements a **Library Management System in Java** designed to manage books, patrons, and the lending process efficiently. The system demonstrates **Object-Oriented Programming (OOP)** concepts, **SOLID design principles**, and **design patterns**.

The application allows librarians to manage books, track patron borrowing history, process book checkouts and returns, and recommend books based on borrowing history.

This project focuses on **clean architecture and object-oriented design** rather than persistence or external systems.

---

## Features

### 1. Book Management
- Add new books to the library
- Remove books from inventory
- Update book information
- Search books by:
    - Title
    - Author
    - ISBN

### 2. Patron Management
- Add new patrons
- Maintain patron information
- Track borrowing history

### 3. Lending System
- Checkout books
- Return books
- Track available and borrowed books

### 4. Reservation System (Observer Pattern)
- Patrons can reserve unavailable books
- When a book becomes available, all waiting patrons receive a notification

### 5. Recommendation System (Strategy Pattern)
- Books are recommended based on patron borrowing history

---

## Technologies Used

- Java
- Java Collections Framework
- Java Logging
- Object-Oriented Programming
- SOLID Design Principles
- Design Patterns

---

## Design Patterns Implemented

### 1. Factory Pattern
Used for creating Book and Patron objects.


Benefits:
- Centralizes object creation
- Improves maintainability

---

### 2. Observer Pattern
Used for the **reservation notification system**.

Components:

Subject:
- `ReservationManager`

Observers:
- `PatronNotification`

When a reserved book becomes available, all registered patrons are notified.

---

### 3. Strategy Pattern
Used for implementing different **book recommendation algorithms**.

Strategy Interface:
- `RecommendationStrategy`

Implementation:
- `HistoryBasedRecommendation`

Allows easy extension for new recommendation algorithms.

---

## Project Structure
