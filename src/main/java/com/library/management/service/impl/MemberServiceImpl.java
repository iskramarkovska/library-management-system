package com.library.management.service.impl;

import com.library.management.dto.CreateMemberDto;
import com.library.management.dto.MemberResponseDto;
import com.library.management.dto.UpdateMemberDto;
import com.library.management.exception.MemberNotFoundException;
import com.library.management.model.Member;
import com.library.management.repository.MemberRepository;
import com.library.management.service.MemberService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public MemberResponseDto createMember(CreateMemberDto createMemberDto) {
        LocalDate joinDate = createMemberDto.joinDate() != null ?
                createMemberDto.joinDate() : LocalDate.now();

        Member member = new Member(
                createMemberDto.name(),
                createMemberDto.email(),
                joinDate
        );
        Member savedMember = memberRepository.save(member);
        return mapToResponseDto(savedMember);
    }

    @Override
    public MemberResponseDto findById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
        return mapToResponseDto(member);
    }

    @Override
    public List<MemberResponseDto> findAll() {
        return memberRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MemberResponseDto updateMember(Long id, UpdateMemberDto updateMemberDto) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));

        member.setName(updateMemberDto.name());
        member.setEmail(updateMemberDto.email());

        Member updatedMember = memberRepository.save(member);
        return mapToResponseDto(updatedMember);
    }

    @Override
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        memberRepository.deleteById(id);
    }

    @Override
    public MemberResponseDto mapToResponseDto(Member member) {
        return new MemberResponseDto(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getJoinDate()
        );
    }
}