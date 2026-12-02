package com.suraj.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.suraj.library.dto.ReservationDto;
import com.suraj.library.entity.Book;
import com.suraj.library.entity.Reservation;
import com.suraj.library.entity.User;
import com.suraj.library.repository.BookRepository;
import com.suraj.library.repository.ReservationRepository;
import com.suraj.library.repository.UserRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public ReservationService(ReservationRepository reservationRepository,
            UserRepository userRepository,
            BookRepository bookRepository) {

        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    public Reservation reserveBook(ReservationDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Only allow reservation if the book is unavailable
        if (book.getAvailableQuantity() > 0) {
            throw new RuntimeException(
                    "Book is available. Please issue the book instead of reserving it.");
        }

        Reservation reservation = new Reservation();

        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setStatus("RESERVED");

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}