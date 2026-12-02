package com.suraj.library.controller;

import com.suraj.library.dto.IssuedBookDto;
import com.suraj.library.service.BookService;
import com.suraj.library.service.IssuedBookService;
import com.suraj.library.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IssueBookPageController {

    private final IssuedBookService issuedBookService;
    private final UserService userService;
    private final BookService bookService;

    public IssueBookPageController(IssuedBookService issuedBookService,
            UserService userService,
            BookService bookService) {

        this.issuedBookService = issuedBookService;
        this.userService = userService;
        this.bookService = bookService;
    }

    // Open Issue Book Page
    @GetMapping("/issue-book")
    public String issueBookPage(Model model) {

        model.addAttribute("issueBook", new IssuedBookDto());
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("books", bookService.getAllBooks());

        return "issue/issue-book";
    }

    // Save Issue
    @PostMapping("/issue-book")
    public String issueBook(@ModelAttribute IssuedBookDto dto) {

        issuedBookService.issueBook(dto);

        return "redirect:/issued-books";
    }

    // Show Issued Books
    @GetMapping("/issued-books")
    public String issuedBooks(Model model) {

        model.addAttribute("issuedBooks",
                issuedBookService.getAllIssuedBooks());

        return "issue/issued-books";
    }

    // Return Book
    @GetMapping("/return-book/{id}")
    public String returnBook(@PathVariable Long id) {

        issuedBookService.returnBook(id);

        return "redirect:/issued-books";
    }

}