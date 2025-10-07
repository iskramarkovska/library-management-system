package com.library.management.service.impl;

import com.library.management.dto.BookResponseDto;
import com.library.management.dto.BorrowRecordResponseDto;
import com.library.management.dto.CreateBorrowRecordDto;
import com.library.management.dto.MemberResponseDto;
import com.library.management.exception.*;
import com.library.management.model.Book;
import com.library.management.model.BorrowRecord;
import com.library.management.model.Member;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.repository.MemberRepository;
import com.library.management.service.BookService;
import com.library.management.service.BorrowRecordService;
import com.library.management.service.MemberService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowRecordServiceImpl implements BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookService bookService;
    private final MemberService memberService;

    public BorrowRecordServiceImpl(
            BorrowRecordRepository borrowRecordRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository,
            BookService bookService,
            MemberService memberService) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @Override
    public BorrowRecordResponseDto borrowBook(CreateBorrowRecordDto createBorrowRecordDto) {
        Book book = bookRepository.findById(createBorrowRecordDto.bookId())
                .orElseThrow(() -> new BookNotFoundException(createBorrowRecordDto.bookId()));

        Member member = memberRepository.findById(createBorrowRecordDto.memberId())
                .orElseThrow(() -> new MemberNotFoundException(createBorrowRecordDto.memberId()));

        if(!book.isAvailable()) {
            throw new BookNotAvailableException(book.getId());
        }

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14); // 14 days loan period

        book.setAvailable(false);
        bookRepository.save(book);

        BorrowRecord borrowRecord = new BorrowRecord(book, member, borrowDate, dueDate);
        BorrowRecord savedRecord = borrowRecordRepository.save(borrowRecord);

        return mapToResponseDto(savedRecord);
    }

    @Override
    public BorrowRecordResponseDto returnBook(Long recordId) {
        BorrowRecord borrowRecord = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new BorrowRecordNotFoundException(recordId));

        if(borrowRecord.getReturnDate() != null) {
            throw new BookAlreadyReturnedException(recordId);
        }

        borrowRecord.setReturnDate(LocalDate.now());
        borrowRecord.getBook().setAvailable(true);

        return mapToResponseDto(borrowRecordRepository.save(borrowRecord));
    }

    @Override
    public BorrowRecordResponseDto findById(Long id) {
        BorrowRecord borrowRecord = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new BorrowRecordNotFoundException(id));
        return mapToResponseDto(borrowRecord);
    }

    @Override
    public List<BorrowRecordResponseDto> findAll() {
        return borrowRecordRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BorrowRecordResponseDto> findAllByMemberId(Long memberId) {
        return borrowRecordRepository.findAllByMemberId(memberId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BorrowRecordResponseDto> findAllByBookId(Long bookId) {
        return borrowRecordRepository.findAllByBookId(bookId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private BorrowRecordResponseDto mapToResponseDto(BorrowRecord borrowRecord) {
        BookResponseDto bookDto = bookService.mapToResponseDto(borrowRecord.getBook());
        MemberResponseDto memberDto = memberService.mapToResponseDto(borrowRecord.getMember());

        return new BorrowRecordResponseDto(
                borrowRecord.getId(),
                bookDto,
                memberDto,
                borrowRecord.getBorrowDate(),
                borrowRecord.getDueDate(),
                borrowRecord.getReturnDate()
        );
    }
}