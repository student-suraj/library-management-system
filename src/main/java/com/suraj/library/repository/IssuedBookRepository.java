package com.suraj.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.library.entity.IssuedBook;
import com.suraj.library.entity.User;

public interface IssuedBookRepository extends JpaRepository<IssuedBook, Long> {

    List<IssuedBook> findByUser(User user);

}