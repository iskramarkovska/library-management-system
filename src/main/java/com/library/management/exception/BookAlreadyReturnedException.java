package com.library.management.exception;

public class BookAlreadyReturnedException extends RuntimeException {
    public BookAlreadyReturnedException(String message) {
        super(message);
    }

    public BookAlreadyReturnedException(Long recordId) {
        super("Book for borrow record " + recordId + " has already been returned");
    }
}