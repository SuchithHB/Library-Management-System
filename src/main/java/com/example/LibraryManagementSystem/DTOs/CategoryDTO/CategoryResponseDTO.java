package com.example.LibraryManagementSystem.DTOs.CategoryDTO;

import com.example.LibraryManagementSystem.model.Book;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponseDTO {

    private int id;

    @NotBlank
    private String name;

    private String description;

    private List<Book> books;
}