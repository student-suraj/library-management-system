package com.suraj.library.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.suraj.library.dto.IssuedBookDto;
import com.suraj.library.entity.Book;
import com.suraj.library.entity.Fine;
import com.suraj.library.entity.IssueStatus;
import com.suraj.library.entity.IssuedBook;
import com.suraj.library.entity.User;
import com.suraj.library.repository.BookRepository;
import com.suraj.library.repository.FineRepository;
import com.suraj.library.repository.IssuedBookRepository;
import com.suraj.library.repository.UserRepository;

@Service
public class IssuedBookService {

    private final IssuedBookRepository issuedBookRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final FineRepository fineRepository;

    public IssuedBookService(IssuedBookRepository issuedBookRepository,
            UserRepository userRepository,
            BookRepository bookRepository,
            FineRepository fineRepository) {

        this.issuedBookRepository = issuedBookRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.fineRepository = fineRepository;
    }

    // Issue Book
    public IssuedBook issueBook(IssuedBookDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        book.setAvailableQuantity(book.getAvailableQuantity() - 1);
        bookRepository.save(book);

        IssuedBook issuedBook = new IssuedBook();

        issuedBook.setUser(user);
        issuedBook.setBook(book);
        issuedBook.setIssueDate(LocalDateTime.now());
        issuedBook.setDueDate(LocalDateTime.now().plusDays(14));
        issuedBook.setStatus(IssueStatus.ISSUED);

        return issuedBookRepository.save(issuedBook);
    }

    // Get All Issued Books
    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBookRepository.findAll();
    }

    // Return Book + Auto Fine
    public IssuedBook returnBook(Long issueId) {

        IssuedBook issuedBook = issuedBookRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issued book not found"));

        if (issuedBook.getStatus() == IssueStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        LocalDateTime returnDate = LocalDateTime.now();

        issuedBook.setReturnDate(returnDate);
        issuedBook.setStatus(IssueStatus.RETURNED);

        Book book = issuedBook.getBook();
        book.setAvailableQuantity(book.getAvailableQuantity() + 1);
        bookRepository.save(book);

        // Fine Calculation (₹5/day)
        if (returnDate.isAfter(issuedBook.getDueDate())) {

            long lateDays = ChronoUnit.DAYS.between(
                    issuedBook.getDueDate(),
                    returnDate);

            Fine fine = new Fine();
            fine.setIssuedBook(issuedBook);
            fine.setDaysLate((int) lateDays);
            fine.setAmount(lateDays * 5.0);
            fine.setPaid(false);

            fineRepository.save(fine);
        }

        return issuedBookRepository.save(issuedBook);
    }
}