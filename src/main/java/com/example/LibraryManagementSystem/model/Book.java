package com.example.LibraryManagementSystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
    public class Book {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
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

        // Many Books -> One Author
        @ManyToOne
        @JoinColumn(name = "author_id")
        private Author author;


        // Many Books -> One Category
        @ManyToOne
        @JoinColumn(name = "category_id")
        private Category category;

        // One Book -> Many Borrow Records
        @OneToMany(mappedBy = "book",
        cascade = CascadeType.ALL)
        private List<BorrowRecord> borrowRecords;
    }

