package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.DTOs.BookDTOs.BookRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordResponseDTO;
import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberRequestDTO;
import com.example.LibraryManagementSystem.Service.BorrowRecordService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Borrow Book operaions")
@RequestMapping("api/BorrowRecords")
public class BorrowRecordController {
    @Autowired
    private BorrowRecordService borrowRecordService;

    @PostMapping("/borrowBook")
    public ResponseEntity<BorrowRecordResponseDTO> borrowBook(@RequestBody BorrowRecordRequestDTO request) {
        return new ResponseEntity<>(borrowRecordService.borrowBook(request), HttpStatus.OK);
    }

    @PostMapping("/returnBook/{id}")
    public ResponseEntity<BorrowRecordResponseDTO> returnBook(@PathVariable int borrowId) {
        return new ResponseEntity<>(borrowRecordService.returnBook(borrowId), HttpStatus.OK);
    }
}
