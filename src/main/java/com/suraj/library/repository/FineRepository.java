package com.suraj.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.library.entity.Fine;

public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByPaidFalse();

}