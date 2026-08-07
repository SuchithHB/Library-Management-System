package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorRequestDTO;
import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorResponseDTO;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.AuthorNotFoundException;
import com.example.LibraryManagementSystem.Mapper.AuthorMapper;
import com.example.LibraryManagementSystem.Repository.AuthorRepo;
import com.example.LibraryManagementSystem.model.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private AuthorMapper mapper;


    public AuthorResponseDTO createAuthor(AuthorRequestDTO authorRequestDTO) {
       Author author = mapper.toEntity(authorRequestDTO);
       Author savedAuthor = authorRepo.save(author);
       return mapper.toResponseDTO(author);
    }

    public List<AuthorResponseDTO> getAllAuthors() {
        List<Author> authors = authorRepo.findAll();
        return mapper.toResponseDTOList(authors);
    }

    public AuthorResponseDTO getAuthorById(int id) {
        Author author = authorRepo.findById(id).orElse(null);
        return mapper.toResponseDTO(author);
    }

    public AuthorResponseDTO updateAuthor(int id, AuthorRequestDTO dto) {
        Author updatedAuthor = authorRepo.findById(id).orElseThrow(()-> new AuthorNotFoundException("Author with id "+id+" not found"));
        mapper.fromAuthorRequestDTOToAuthor(dto, updatedAuthor);
        Author savedAuthor = authorRepo.save(updatedAuthor);
        return mapper.toResponseDTO(savedAuthor);

    }

    public void deleteAuthor(int id) {
        authorRepo.deleteById(id);
    }
}
