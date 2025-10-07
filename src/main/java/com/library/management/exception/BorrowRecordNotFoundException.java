package com.library.management.exception;

public class BorrowRecordNotFoundException extends RuntimeException {
    public BorrowRecordNotFoundException(String message) {
        super(message);
    }

    public BorrowRecordNotFoundException(Long id) {
        super("Borrow record not found with id: " + id);
    }
}