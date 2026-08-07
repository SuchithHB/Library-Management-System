package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.model.Author;
import com.example.LibraryManagementSystem.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRecordRepo extends JpaRepository<BorrowRecord, Integer> {

}
