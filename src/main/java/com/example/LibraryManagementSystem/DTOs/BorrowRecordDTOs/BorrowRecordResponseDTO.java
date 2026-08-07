package com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs;

import com.example.LibraryManagementSystem.model.Book;
import com.example.LibraryManagementSystem.model.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecordResponseDTO {

    private int id;

    private LocalDate issueDate;

    private LocalDate dueDate;

    private LocalDate returnDate;

    private Book book;

    private Member member;
}