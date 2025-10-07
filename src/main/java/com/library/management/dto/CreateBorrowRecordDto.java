package com.library.management.dto;

import jakarta.validation.constraints.NotNull;

public record CreateBorrowRecordDto(
        @NotNull(message = "Book ID is required")
        Long bookId,

        @NotNull(message = "Member ID is required")
        Long memberId
) {}