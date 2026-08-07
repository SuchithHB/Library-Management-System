package com.example.LibraryManagementSystem.Mapper;

import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordRequestDTO;
import com.example.LibraryManagementSystem.DTOs.BorrowRecordDTOs.BorrowRecordResponseDTO;
import com.example.LibraryManagementSystem.model.BorrowRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel="spring")
public interface BorrowRecordMapper {
    BorrowRecord toEntity(BorrowRecordRequestDTO borrowRecordRequestDTO);
    BorrowRecordResponseDTO toResponseDTO(BorrowRecord borrowRecord);
    BorrowRecord fromRequestDTOtoBorrowRecord(BorrowRecordRequestDTO borrowRecordRequestDTO, @MappingTarget BorrowRecord borrowRecord);
    List<BorrowRecord> toEntityList(List<BorrowRecordRequestDTO> borrowRecordRequestDTO);
    List<BorrowRecordResponseDTO> toResponseDTOList(List<BorrowRecord> borrowRecord);


}
