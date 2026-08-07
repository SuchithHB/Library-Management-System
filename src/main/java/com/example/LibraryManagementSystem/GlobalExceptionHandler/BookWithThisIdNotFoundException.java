package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class BookWithThisIdNotFoundException extends RuntimeException{
    public BookWithThisIdNotFoundException(String message) {
        super(message);
    }
}
