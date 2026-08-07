package com.example.LibraryManagementSystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String phone;

    private LocalDate membershipDate;

    // One Member -> Many Borrow Records
    @OneToMany(mappedBy = "member",
               cascade = CascadeType.ALL)
    private List<BorrowRecord> borrowRecords;
}