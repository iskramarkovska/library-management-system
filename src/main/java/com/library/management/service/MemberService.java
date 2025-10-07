package com.library.management.service;

import com.library.management.dto.CreateMemberDto;
import com.library.management.dto.MemberResponseDto;
import com.library.management.dto.UpdateMemberDto;
import com.library.management.model.Member;

import java.util.List;

public interface MemberService {
    MemberResponseDto createMember(CreateMemberDto createMemberDto);
    MemberResponseDto findById(Long id);
    List<MemberResponseDto> findAll();
    MemberResponseDto updateMember(Long id, UpdateMemberDto updateMemberDto);
    void deleteMember(Long id);
    MemberResponseDto mapToResponseDto(Member member);
}