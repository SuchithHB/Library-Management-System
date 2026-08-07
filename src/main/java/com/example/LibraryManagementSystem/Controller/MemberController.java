package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberRequestDTO;
import com.example.LibraryManagementSystem.DTOs.MemberDTO.MemberResponseDTO;
import com.example.LibraryManagementSystem.Service.MemberService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Member Operations")
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping("/createMember")
    public ResponseEntity<MemberResponseDTO> createMember(
            @Valid @RequestBody MemberRequestDTO memberRequestDTO) {

        return new ResponseEntity<>(
                memberService.createMember(memberRequestDTO),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/getAllMembers")
    public ResponseEntity<List<MemberResponseDTO>> getAllMembers() {

        return new ResponseEntity<>(
                memberService.getAllMembers(),
                HttpStatus.OK
        );
    }

    @GetMapping("/getMemberById/{id}")
    public ResponseEntity<MemberResponseDTO> getMemberById(@PathVariable int id) {

        return new ResponseEntity<>(
                memberService.getMemberById(id),
                HttpStatus.OK
        );
    }

    @PutMapping("/updateMember/{id}")
    public ResponseEntity<MemberResponseDTO> updateMember(
            @PathVariable int id,
            @Valid @RequestBody MemberRequestDTO memberRequestDTO) {

        return new ResponseEntity<>(
                memberService.updateMember(id, memberRequestDTO),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/deleteMember/{id}")
    public ResponseEntity<String> deleteMember(@PathVariable int id) {

        memberService.deleteMember(id);

        return new ResponseEntity<>(
                "Member deleted successfully",
                HttpStatus.OK
        );
    }
}