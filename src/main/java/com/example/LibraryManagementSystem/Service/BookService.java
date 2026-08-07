package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookResponseDTO;

import com.example.LibraryManagementSystem.GlobalExceptionHandler.AuthorNotFoundException;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.BookWithThisIdNotFoundException;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.CategoryNotFoundException;
import com.example.LibraryManagementSystem.Mapper.BookMapper;
import com.example.LibraryManagementSystem.Repository.AuthorRepo;
import com.example.LibraryManagementSystem.Repository.BookRepo;
import com.example.LibraryManagementSystem.Repository.CategoryRepo;
import com.example.LibraryManagementSystem.model.Author;
import com.example.LibraryManagementSystem.model.Book;
import com.example.LibraryManagementSystem.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private BookMapper bookMapper;

    // CREATE
    public BookResponseDTO createBook(BookRequestDTO request) {

        Book book = bookMapper.toEntity(request);

        Author author = authorRepo.findById(request.getAuthorId())
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Author not found with id : " + request.getAuthorId()));

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Category not found with id : " + request.getCategoryId()));

        book.setAuthor(author);
        book.setCategory(category);
        System.out.println("Book created");
        Book savedBook = bookRepo.save(book);

        return bookMapper.toResponseDTO(savedBook);
    }

    // GET ALL
    public List<BookResponseDTO> getAllBooks() {

        List<Book> books = bookRepo.findAll();

        return bookMapper.toResponseDTOList(books);
    }

    // GET BY ID
    public BookResponseDTO getBookById(int id) {

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Book not found with id : " + id));

        return bookMapper.toResponseDTO(book);
    }

    // UPDATE
    public BookResponseDTO updateBook(int id, BookRequestDTO request) {

        Book existingBook = bookRepo.findById(id)
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Book not found with id : " + id));

       bookMapper.fromBookRequestDTOToBook(request, existingBook);



        Author author = authorRepo.findById(request.getAuthorId())
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Author not found with id : " + request.getAuthorId()));

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Category not found with id : " + request.getCategoryId()));

        existingBook.setAuthor(author);
        existingBook.setCategory(category);

        Book updatedBook = bookRepo.save(existingBook);

        return bookMapper.toResponseDTO(updatedBook);
    }

    // DELETE
    public void deleteBook(int id) {

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new BookWithThisIdNotFoundException("Book not found with id : " + id));

        bookRepo.delete(book);
    }
}