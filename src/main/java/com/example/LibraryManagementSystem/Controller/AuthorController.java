package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorRequestDTO;
import com.example.LibraryManagementSystem.DTOs.AuthorDTOs.AuthorResponseDTO;
import com.example.LibraryManagementSystem.Service.AuthorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name="Author operations")
@RequestMapping("api/author")
public class AuthorController {
    @Autowired
    private AuthorService authorService;
    //	Phase 1 - Author CRUD
//	Create Author
    @PostMapping("/createAuthor")
    public AuthorResponseDTO createAuthor(@RequestBody AuthorRequestDTO dto) {
        return authorService.createAuthor(dto);
    }
//	Get All Authors
    @GetMapping("/getAllAuthors")
    public List<AuthorResponseDTO> getAllAuthors() {
        return authorService.getAllAuthors();
    }
//	Get Author By ID
    @GetMapping("/getAuthorById/{id}")
    public AuthorResponseDTO getAuthorById(@PathVariable int id) {
        return authorService.getAuthorById(id);
    }

//	Update Author
    @PutMapping("/updateAuthor/{id}")
    public AuthorResponseDTO updateAuthor(@PathVariable int id,@RequestBody AuthorRequestDTO dto) {
        return authorService.updateAuthor(id, dto);
    }
//	Delete Author
    @DeleteMapping("/deleteAuthor/{id}")
    public void deleteAuthor(@PathVariable int id) {
        authorService.deleteAuthor(id);
    }
}
