package com.library.management.service;

import com.library.management.dto.BookResponseDto;
import com.library.management.dto.CreateBookDto;
import com.library.management.dto.UpdateBookDto;
import com.library.management.model.Book;

import java.util.List;

public interface BookService {
    BookResponseDto createBook(CreateBookDto createBookDto);
    BookResponseDto findById(Long id);
    List<BookResponseDto> findAll();
    BookResponseDto updateBook(Long id, UpdateBookDto updateBookDto);
    void deleteBook(Long id);
    BookResponseDto mapToResponseDto(Book book);
}