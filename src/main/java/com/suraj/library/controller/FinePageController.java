package com.suraj.library.controller;

import com.suraj.library.service.FineService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FinePageController {

    private final FineService fineService;

    public FinePageController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping("/fines")
    public String finesPage(Model model) {

        model.addAttribute("fines",
                fineService.getAllFines());

        return "fine/fines";
    }

    @GetMapping("/pay-fine/{id}")
    public String payFine(@PathVariable Long id) {

        fineService.markFinePaid(id);

        return "redirect:/fines";
    }

    @GetMapping("/delete-fine/{id}")
    public String deleteFine(@PathVariable Long id) {

        fineService.deleteFine(id);

        return "redirect:/fines";
    }

}