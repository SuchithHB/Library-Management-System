package com.example.LibraryManagementSystem.Mapper;

import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorRequestDTO;
import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorResponseDTO;
import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookResponseDTO;
import com.example.LibraryManagementSystem.model.Author;
import com.example.LibraryManagementSystem.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel="spring")
public interface BookMapper{
    Book toEntity(BookRequestDTO bookRequestDTO);
    BookResponseDTO toResponseDTO(Book book);
    List<Book> toEntityList(List<BookRequestDTO> BookrRequestDTOList);
    List<BookResponseDTO> toResponseDTOList(List<Book> books);
    void fromBookRequestDTOToBook(BookRequestDTO BookRequestDTO, @MappingTarget Book boot);

}
