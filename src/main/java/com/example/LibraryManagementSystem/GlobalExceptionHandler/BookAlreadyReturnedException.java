package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class BookAlreadyReturnedException extends RuntimeException{
    public BookAlreadyReturnedException(String message){
        super(message);
    }
}
