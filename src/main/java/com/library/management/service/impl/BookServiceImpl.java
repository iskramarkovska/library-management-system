package com.library.management.service.impl;

import com.library.management.dto.BookResponseDto;
import com.library.management.dto.CreateBookDto;
import com.library.management.dto.UpdateBookDto;
import com.library.management.exception.BookCurrentlyBorrowedException;
import com.library.management.exception.BookNotFoundException;
import com.library.management.model.Book;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public BookServiceImpl(BookRepository bookRepository, BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Override
    public BookResponseDto createBook(CreateBookDto createBookDto) {
        Book book = new Book(
                createBookDto.title(),
                createBookDto.author(),
                createBookDto.isbn(),
                createBookDto.publicationYear(),
                true
        );
        Book savedBook = bookRepository.save(book);
        return mapToResponseDto(savedBook);
    }

    @Override
    public BookResponseDto findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        return mapToResponseDto(book);
    }

    @Override
    public List<BookResponseDto> findAll() {
        return bookRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public BookResponseDto updateBook(Long id, UpdateBookDto updateBookDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        book.setTitle(updateBookDto.title());
        book.setAuthor(updateBookDto.author());
        book.setIsbn(updateBookDto.isbn());
        book.setPublicationYear(updateBookDto.publicationYear());

        Book updatedBook = bookRepository.save(book);
        return mapToResponseDto(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }

        if (borrowRecordRepository.existsByBookIdAndReturnDateIsNull(id)) {
            throw new BookCurrentlyBorrowedException(id);
        }

        bookRepository.deleteById(id);
    }

    @Override
    public BookResponseDto mapToResponseDto(Book book) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.isAvailable()
        );
    }
}