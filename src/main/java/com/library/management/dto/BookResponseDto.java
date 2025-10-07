package com.library.management.dto;

public record BookResponseDto(
        Long id,
        String title,
        String author,
        String isbn,
        int publicationYear,
        boolean isAvailable
) {}