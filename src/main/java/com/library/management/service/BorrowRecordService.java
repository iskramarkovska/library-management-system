package com.library.management.service;

import com.library.management.dto.BorrowRecordResponseDto;
import com.library.management.dto.CreateBorrowRecordDto;

import java.util.List;

public interface BorrowRecordService {
    BorrowRecordResponseDto borrowBook(CreateBorrowRecordDto createBorrowRecordDto);
    BorrowRecordResponseDto returnBook(Long recordId);
    BorrowRecordResponseDto findById(Long id);
    List<BorrowRecordResponseDto> findAll();
    List<BorrowRecordResponseDto> findAllByMemberId(Long memberId);
    List<BorrowRecordResponseDto> findAllByBookId(Long bookId);
}