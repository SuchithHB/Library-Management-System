package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(String message) {
        super(message);

    }
}
