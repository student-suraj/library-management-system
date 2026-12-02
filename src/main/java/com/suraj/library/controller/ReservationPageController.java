package com.suraj.library.controller;

import com.suraj.library.dto.ReservationDto;
import com.suraj.library.service.BookService;
import com.suraj.library.service.ReservationService;
import com.suraj.library.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReservationPageController {

    private final ReservationService reservationService;
    private final UserService userService;
    private final BookService bookService;

    public ReservationPageController(ReservationService reservationService,
            UserService userService,
            BookService bookService) {

        this.reservationService = reservationService;
        this.userService = userService;
        this.bookService = bookService;
    }

    @GetMapping("/reservations")
    public String reservationPage(Model model) {

        model.addAttribute("reservation", new ReservationDto());
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("reservations", reservationService.getAllReservations());

        return "reservation/reservations";
    }

    @PostMapping("/reservations")
    public String reserveBook(@ModelAttribute ReservationDto dto) {

        reservationService.reserveBook(dto);

        return "redirect:/reservations";
    }

}