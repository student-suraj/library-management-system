package com.suraj.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.suraj.library.entity.Contact;
import com.suraj.library.repository.ContactRepository;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public Contact saveMessage(Contact contact) {
        return contactRepository.save(contact);
    }

    public List<Contact> getAllMessages() {
        return contactRepository.findAll();
    }
}