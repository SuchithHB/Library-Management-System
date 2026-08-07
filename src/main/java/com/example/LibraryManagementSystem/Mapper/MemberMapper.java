package com.example.LibraryManagementSystem.Mapper;

import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberRequestDTO;
import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberResponseDTO;
import com.example.LibraryManagementSystem.model.Member;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {
    Member toEntity(MemberRequestDTO memberRequestDTO);
    MemberResponseDTO toResponseDTO(Member member);
    List<Member> toEntityList(List<MemberRequestDTO> memberRequestDTOList);
    List<MemberResponseDTO> toResponseDTOList(List<Member> members);
    void fromMemberRequestDTOToMember(MemberRequestDTO memberRequestDTO, @MappingTarget Member member);

}
