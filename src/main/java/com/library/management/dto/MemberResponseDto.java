package com.library.management.dto;

import java.time.LocalDate;

public record MemberResponseDto(
        Long id,
        String name,
        String email,
        LocalDate joinDate
) {}