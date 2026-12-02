package com.suraj.library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.suraj.library.entity.Book;
import com.suraj.library.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add Book
    public Book addBook(Book book) {

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new RuntimeException("Book with this ISBN already exists.");
        }

        book.setAvailableQuantity(book.getQuantity());

        return bookRepository.save(book);
    }

    // Get All Books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get Book By ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Get Books By Category
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }

    // Search By Title
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Search By Author
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Search By Category
    public List<Book> searchByCategory(String category) {
        return bookRepository.findByCategoryContainingIgnoreCase(category);
    }

    // Update Book
    public Book updateBook(Long id, Book updatedBook) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Check duplicate ISBN
        Optional<Book> existingBook = bookRepository.findByIsbn(updatedBook.getIsbn());

        if (existingBook.isPresent()
                && !existingBook.get().getId().equals(id)) {

            throw new RuntimeException("Book with this ISBN already exists.");
        }

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());
        book.setCategory(updatedBook.getCategory());
        book.setQuantity(updatedBook.getQuantity());
        book.setAvailableQuantity(updatedBook.getAvailableQuantity());

        return bookRepository.save(book);
    }

    // Delete Book
    public void deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }

        bookRepository.deleteById(id);
    }

    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }
}