package com.example.LibraryManagementSystem.Mapper;


import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorRequestDTO;
import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorResponseDTO;
import com.example.LibraryManagementSystem.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel="spring")
public interface AuthorMapper {
    Author toEntity(AuthorRequestDTO authorRequestDTO);
    AuthorResponseDTO toResponseDTO(Author author);
    List<Author> toEntityList(List<AuthorRequestDTO> authorRequestDTOList);
    List<AuthorResponseDTO> toResponseDTOList(List<Author> authors);
    void fromAuthorRequestDTOToAuthor(AuthorRequestDTO authorRequestDTO, @MappingTarget Author author);


}
