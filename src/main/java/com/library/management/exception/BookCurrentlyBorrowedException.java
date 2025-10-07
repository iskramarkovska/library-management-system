package com.library.management.exception;

public class BookCurrentlyBorrowedException extends RuntimeException {
    public BookCurrentlyBorrowedException(String message) {
        super(message);
    }

    public BookCurrentlyBorrowedException(Long bookId) {
        super("Cannot delete book with id " + bookId + " as it is currently borrowed");
    }
}