package com.suraj.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login-page")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register-page")
    public String register() {
        return "auth/register";
    }

    @GetMapping("/edit-book")
    public String editBook() {
        return "books/edit-book";
    }

}