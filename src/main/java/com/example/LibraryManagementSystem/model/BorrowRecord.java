package com.example.LibraryManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.tomcat.jni.Library;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate issueDate;

    private LocalDate dueDate;

    private LocalDate returnDate;

    // Many Borrow Records -> One Book
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
    // Many Borrow Records -> One Member
    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

}