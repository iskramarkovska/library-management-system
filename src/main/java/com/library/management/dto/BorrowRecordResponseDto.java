package com.library.management.dto;

import java.time.LocalDate;

public record BorrowRecordResponseDto(
        Long id,
        BookResponseDto book,
        MemberResponseDto member,
        LocalDate borrowDate,
        LocalDate dueDate,
        LocalDate returnDate
) {}