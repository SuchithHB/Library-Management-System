package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
