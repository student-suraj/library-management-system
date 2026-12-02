package com.suraj.library.controller;

import com.suraj.library.repository.BookRepository;
import com.suraj.library.repository.UserRepository;
import com.suraj.library.repository.IssuedBookRepository;
import com.suraj.library.repository.ReservationRepository;
import com.suraj.library.repository.FineRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final IssuedBookRepository issuedBookRepository;
    private final ReservationRepository reservationRepository;
    private final FineRepository fineRepository;

    public DashboardController(BookRepository bookRepository,
            UserRepository userRepository,
            IssuedBookRepository issuedBookRepository,
            ReservationRepository reservationRepository,
            FineRepository fineRepository) {

        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.issuedBookRepository = issuedBookRepository;
        this.reservationRepository = reservationRepository;
        this.fineRepository = fineRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalBooks", bookRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("issuedBooks", issuedBookRepository.count());
        model.addAttribute("reservations", reservationRepository.count());
        model.addAttribute("totalFines", fineRepository.count());
        model.addAttribute("books", bookRepository.findAll());
        return "dashboard/dashboard";
    }
}