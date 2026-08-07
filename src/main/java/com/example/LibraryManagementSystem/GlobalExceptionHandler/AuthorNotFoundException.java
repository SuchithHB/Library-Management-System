package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class AuthorNotFoundException extends RuntimeException{
    public AuthorNotFoundException(String message) {
        super(message);

    }
}
