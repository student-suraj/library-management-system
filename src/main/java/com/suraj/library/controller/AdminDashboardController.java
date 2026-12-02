package com.suraj.library.controller;

import com.suraj.library.repository.BookRepository;
import com.suraj.library.repository.ContactRepository;
import com.suraj.library.repository.FineRepository;
import com.suraj.library.repository.IssuedBookRepository;
import com.suraj.library.repository.ReservationRepository;
import com.suraj.library.repository.UserRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final IssuedBookRepository issuedBookRepository;
    private final ReservationRepository reservationRepository;
    private final FineRepository fineRepository;
    private final ContactRepository contactRepository;

    public AdminDashboardController(
            BookRepository bookRepository,
            UserRepository userRepository,
            IssuedBookRepository issuedBookRepository,
            ReservationRepository reservationRepository,
            FineRepository fineRepository,
            ContactRepository contactRepository) {

        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.issuedBookRepository = issuedBookRepository;
        this.reservationRepository = reservationRepository;
        this.fineRepository = fineRepository;
        this.contactRepository = contactRepository;
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("totalBooks", bookRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("issuedBooks", issuedBookRepository.count());
        model.addAttribute("pendingFines", fineRepository.count());
        model.addAttribute("reservations", reservationRepository.count());
        model.addAttribute("contactMessages", contactRepository.count());

        return "admin/admin-dashboard";
    }
}