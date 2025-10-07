package com.library.management.dto;

import jakarta.validation.constraints.*;

public record CreateBookDto(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Author is required")
        String author,

        @NotBlank(message = "ISBN is required")
        String isbn,

        @Min(value = 1000, message = "Publication year must be valid")
        @Max(value = 2100, message = "Publication year must be valid")
        int publicationYear
) {}