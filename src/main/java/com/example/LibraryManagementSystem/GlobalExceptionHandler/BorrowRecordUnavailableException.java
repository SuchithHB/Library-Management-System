package com.example.LibraryManagementSystem.GlobalExceptionHandler;

import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordResponseDTO;

public class BorrowRecordUnavailableException extends RuntimeException{
    public BorrowRecordUnavailableException(String message){
        super(message);
    }

}
