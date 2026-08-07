package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordResponseDTO;
import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberRequestDTO;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.*;
import com.example.LibraryManagementSystem.Mapper.BorrowRecordMapper;
import com.example.LibraryManagementSystem.Repository.BookRepo;
import com.example.LibraryManagementSystem.Repository.BorrowRecordRepo;
import com.example.LibraryManagementSystem.Repository.MemberRepo;
import com.example.LibraryManagementSystem.model.Book;
import com.example.LibraryManagementSystem.model.BorrowRecord;
import com.example.LibraryManagementSystem.model.Member;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;

@Service
public class BorrowRecordService {
    @Autowired
    private BorrowRecordRepo borrowRecordRepo;

    @Autowired
    private MemberRepo memberRepo;

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    @Transactional
    public BorrowRecordResponseDTO borrowBook(BorrowRecordRequestDTO request) {
        Book book = bookRepo.findById(request.getBookId()).orElseThrow(()->new BookWithThisIdNotFoundException("Book with the id "+request.getBookId()+" not found"));
        Member member = memberRepo.findById(request.getMemberId()).orElseThrow(()->new MemberNotFoundException("Member with the id "+request.getMemberId()+" not found"));
        if(book.getAvailableCopies() <= 0){
            throw new BookUnavailableException("Book with the id "+request.getBookId()+" is unavailable");
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);
        BorrowRecord borrowRecord = new BorrowRecord();
        borrowRecord.setBook(book);
        borrowRecord.setMember(member);
        borrowRecord.setIssueDate(LocalDate.now());
        borrowRecord.setDueDate(borrowRecord.getIssueDate().plusDays(14));
        BorrowRecord savedRecord = borrowRecordRepo.save(borrowRecord);
        return borrowRecordMapper.toResponseDTO(savedRecord);
    }

    @Transactional
    public BorrowRecordResponseDTO returnBook(int borrowId) {
        BorrowRecord borrowRecord = borrowRecordRepo.findById(borrowId).orElseThrow(()->new BorrowRecordUnavailableException("Book with the id "+borrowId+" not found"));
        if(borrowRecord.getReturnDate() != null){
            throw new BookAlreadyReturnedException("Book with the id "+borrowId+" is already returned");
        }
        Book book = borrowRecord.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        borrowRecord.setReturnDate(LocalDate.now());
        bookRepo.save(book);
        BorrowRecord savedRecord = borrowRecordRepo.save(borrowRecord);
        return borrowRecordMapper.toResponseDTO(savedRecord);
    }
}
