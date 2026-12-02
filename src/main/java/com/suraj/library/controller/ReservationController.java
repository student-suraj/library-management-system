package com.suraj.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.suraj.library.dto.ReservationDto;
import com.suraj.library.entity.Reservation;
import com.suraj.library.service.ReservationService;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<Reservation> reserveBook(
            @RequestBody ReservationDto dto) {

        return ResponseEntity.ok(reservationService.reserveBook(dto));
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {

        return ResponseEntity.ok(reservationService.getAllReservations());
    }
}