package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class BookUnavailableException extends RuntimeException{
    public BookUnavailableException(String message) {
        super(message);
    }
}
