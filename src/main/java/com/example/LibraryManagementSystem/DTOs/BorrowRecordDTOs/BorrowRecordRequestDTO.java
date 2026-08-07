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
public class BorrowRecordRequestDTO {

    private LocalDate issueDate;

    private LocalDate dueDate;

    private LocalDate returnDate;

    private int bookId;
    // Many Borrow Records -> One Member

    private int memberId;
}
