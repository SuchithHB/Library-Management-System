package com.example.LibraryManagementSystem.DTOs.MemberDTO;

import com.example.LibraryManagementSystem.model.BorrowRecord;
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
public class MemberResponseDTO {

    private int id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String phone;

    private LocalDate membershipDate;

    private List<BorrowRecord> borrowRecords;
}
