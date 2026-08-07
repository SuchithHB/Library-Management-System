package com.example.LibraryManagementSystem.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
    public class Author {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        @NotBlank
        private String name;

        @Email
        private String email;

        private String biography;

        // One Author -> Many Books
        @OneToMany(mappedBy="author",
                  cascade=CascadeType.ALL,
                  fetch=FetchType.EAGER)
        private List<Book> books;
    }

