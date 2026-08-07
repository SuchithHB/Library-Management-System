package com.example.LibraryManagementSystem.DTOs.BookDTOs;

import com.example.LibraryManagementSystem.model.Author;
import com.example.LibraryManagementSystem.model.BorrowRecord;
import com.example.LibraryManagementSystem.model.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDTO {


    private int id;

    @NotBlank
    private String title;

    @NotBlank
    private String isbn;

    @Positive
    private double price;

    @Positive
    private int publicationYear;

    @PositiveOrZero
    private int totalCopies;

    @PositiveOrZero
    private int availableCopies;

    private Author author;

    private Category category;

    private List<BorrowRecord> borrowRecords;
}

