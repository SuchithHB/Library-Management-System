package com.example.LibraryManagementSystem.GlobalExceptionHandler;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AuthorNotFoundException.class)
    public String handleAuthorNotFound(AuthorNotFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(BookWithThisIdNotFoundException.class)
    public String handleBookNotFound(BookWithThisIdNotFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(BorrowRecordNotFound.class)
    public String handleBorrowRecordNotFound(BorrowRecordNotFound ex){
        return ex.getMessage();
    }
    @ExceptionHandler(CategoryNotFoundException.class)
    public String handleCategoryNotFound(CategoryNotFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(MemberNotFoundException.class)
    public String handleMemberNotFound(MemberNotFoundException ex){return ex.getMessage();}
    @ExceptionHandler(BookUnavailableException.class)
    public String handleBookUnavailable(BookUnavailableException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(BorrowRecordUnavailableException.class)
    public String handleBorrowRecordUnavailable(BorrowRecordUnavailableException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(BookAlreadyReturnedException.class)
    public String BookAlreadyReturned(BookAlreadyReturnedException ex){
        return ex.getMessage();
    }
}

