package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberRequestDTO;
import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberResponseDTO;
import com.example.LibraryManagementSystem.GlobalExceptionHandler.MemberNotFoundException;
import com.example.LibraryManagementSystem.Mapper.MemberMapper;
import com.example.LibraryManagementSystem.Repository.MemberRepo;
import com.example.LibraryManagementSystem.model.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepo memberRepo;

    @Autowired
    private MemberMapper memberMapper;

    // CREATE
    public MemberResponseDTO createMember(MemberRequestDTO request) {

        Member member = memberMapper.toEntity(request);

        Member savedMember = memberRepo.save(member);

        return memberMapper.toResponseDTO(savedMember);
    }

    // GET ALL
    public List<MemberResponseDTO> getAllMembers() {

        List<Member> members = memberRepo.findAll();

        return memberMapper.toResponseDTOList(members);
    }

    // GET BY ID
    public MemberResponseDTO getMemberById(int id) {

        Member member = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with id : " + id));

        return memberMapper.toResponseDTO(member);
    }

    // UPDATE
    public MemberResponseDTO updateMember(int id, MemberRequestDTO request) {

        Member existingMember = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with id : " + id));

        memberMapper.fromMemberRequestDTOToMember(request, existingMember);

        Member updatedMember = memberRepo.save(existingMember);

        return memberMapper.toResponseDTO(updatedMember);
    }

    // DELETE
    public void deleteMember(int id) {

        Member member = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with id : " + id));

        memberRepo.delete(member);
    }
}