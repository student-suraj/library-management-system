package com.suraj.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.library.entity.Reservation;
import com.suraj.library.entity.User;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser(User user);

}