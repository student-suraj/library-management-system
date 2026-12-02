package com.suraj.library.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.library.dto.DashboardResponse;
import com.suraj.library.repository.BookRepository;
import com.suraj.library.repository.ContactRepository;
import com.suraj.library.repository.FineRepository;
import com.suraj.library.repository.IssuedBookRepository;
import com.suraj.library.repository.ReservationRepository;
import com.suraj.library.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final IssuedBookRepository issuedBookRepository;
    private final ReservationRepository reservationRepository;
    private final ContactRepository contactRepository;
    private final FineRepository fineRepository;

    public AdminController(BookRepository bookRepository,
            UserRepository userRepository,
            IssuedBookRepository issuedBookRepository,
            ReservationRepository reservationRepository,
            ContactRepository contactRepository,
            FineRepository fineRepository) {

        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.issuedBookRepository = issuedBookRepository;
        this.reservationRepository = reservationRepository;
        this.contactRepository = contactRepository;
        this.fineRepository = fineRepository;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponse> getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalBooks(bookRepository.count());
        response.setTotalUsers(userRepository.count());
        response.setTotalIssuedBooks(issuedBookRepository.count());
        response.setTotalReservations(reservationRepository.count());
        response.setTotalContactMessages(contactRepository.count());
        response.setTotalPendingFines(fineRepository.findByPaidFalse().size());

        return ResponseEntity.ok(response);
    }

}