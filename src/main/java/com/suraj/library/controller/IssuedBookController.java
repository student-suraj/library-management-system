package com.suraj.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.suraj.library.dto.IssuedBookDto;
import com.suraj.library.entity.IssuedBook;
import com.suraj.library.service.IssuedBookService;

@RestController
@RequestMapping("/api/issued-books")
public class IssuedBookController {

    private final IssuedBookService issuedBookService;

    public IssuedBookController(IssuedBookService issuedBookService) {
        this.issuedBookService = issuedBookService;
    }

    @PostMapping
    public ResponseEntity<IssuedBook> issueBook(@RequestBody IssuedBookDto dto) {
        return ResponseEntity.ok(issuedBookService.issueBook(dto));
    }

    @GetMapping
    public ResponseEntity<List<IssuedBook>> getAllIssuedBooks() {
        return ResponseEntity.ok(issuedBookService.getAllIssuedBooks());
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<IssuedBook> returnBook(@PathVariable Long id) {

        return ResponseEntity.ok(issuedBookService.returnBook(id));
    }
}