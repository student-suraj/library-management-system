package com.suraj.library.controller;

import com.suraj.library.entity.Book;
import com.suraj.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookPageController {

    private final BookService bookService;

    public BookPageController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books-page")
    public String booksPage(
            @RequestParam(value = "title", required = false) String title,
            Model model) {

        if (title != null && !title.trim().isEmpty()) {
            model.addAttribute("books", bookService.searchByTitle(title));
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }

        model.addAttribute("title", title);

        return "books/books";
    }

    @GetMapping("/add-book")
    public String addBookPage(Model model) {

        model.addAttribute("book", new Book());

        return "books/add-book";
    }

    @PostMapping("/save-book")
    public String saveBook(@ModelAttribute Book book) {

        bookService.addBook(book);

        return "redirect:/books-page";
    }

    @GetMapping("/edit-book/{id}")
    public String editBookPage(@PathVariable Long id, Model model) {

        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        model.addAttribute("book", book);

        return "books/edit-book";
    }

    @PostMapping("/update-book/{id}")
    public String updateBook(@PathVariable Long id,
            @ModelAttribute Book book) {

        bookService.updateBook(id, book);

        return "redirect:/books-page";
    }

    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return "redirect:/books-page";
    }

    @GetMapping("/search-books")
    public String searchBooks(@RequestParam String keyword, Model model) {

        model.addAttribute("books", bookService.searchBooks(keyword));

        return "books/books";
    }

}