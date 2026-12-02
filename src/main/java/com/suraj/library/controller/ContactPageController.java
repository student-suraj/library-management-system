package com.suraj.library.controller;

import com.suraj.library.entity.Contact;
import com.suraj.library.service.ContactService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ContactPageController {

    private final ContactService contactService;

    public ContactPageController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contact")
    public String contactPage(Model model) {

        model.addAttribute("contact", new Contact());
        model.addAttribute("contacts", contactService.getAllMessages());

        return "contact/contact";
    }

    @PostMapping("/contact")
    public String saveContact(@ModelAttribute Contact contact) {

        contactService.saveMessage(contact);

        return "redirect:/contact";
    }
}