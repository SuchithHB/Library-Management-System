package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class BorrowRecordNotFound extends RuntimeException{
    public BorrowRecordNotFound(String message) {
        super(message);
    }

}
