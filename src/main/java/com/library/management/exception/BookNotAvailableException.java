package com.library.management.exception;

public class BookNotAvailableException extends RuntimeException{
    public BookNotAvailableException(String message) {
        super(message);
    }

    public BookNotAvailableException(Long bookId) {
        super("Book with id " + bookId + "is not available for borrowing");
    }
}
