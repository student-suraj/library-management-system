package com.suraj.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.library.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}