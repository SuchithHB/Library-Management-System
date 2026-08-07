package com.example.LibraryManagementSystem.DTOs.AuthorDTOs;

import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookResponseDTO;
import com.example.LibraryManagementSystem.model.Book;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorResponseDTO {

    private int id;

    @NotBlank
    private String name;

    @Email
    private String email;

    private String biography;

    private List<BookResponseDTO> books;
}

