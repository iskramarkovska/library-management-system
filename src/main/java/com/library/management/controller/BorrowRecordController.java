package com.library.management.controller;

import com.library.management.dto.BorrowRecordResponseDto;
import com.library.management.dto.CreateBorrowRecordDto;
import com.library.management.service.BorrowRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    public BorrowRecordController(BorrowRecordService borrowRecordService) {
        this.borrowRecordService = borrowRecordService;
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecordResponseDto>> findAll(
            @RequestParam(required = false) Long bookId,
            @RequestParam(required = false) Long memberId
    ) {
        if (memberId != null)
            return ResponseEntity.ok(borrowRecordService.findAllByMemberId(memberId));
        if (bookId != null)
            return ResponseEntity.ok(borrowRecordService.findAllByBookId(bookId));

        return ResponseEntity.ok(borrowRecordService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(borrowRecordService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BorrowRecordResponseDto> borrowBook(@Valid @RequestBody CreateBorrowRecordDto createBorrowRecordDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(borrowRecordService.borrowBook(createBorrowRecordDto));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowRecordResponseDto> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(borrowRecordService.returnBook(id));
    }
}