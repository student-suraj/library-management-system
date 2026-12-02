package com.suraj.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.suraj.library.entity.Fine;
import com.suraj.library.service.FineService;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    // Get All Fines
    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        return ResponseEntity.ok(fineService.getAllFines());
    }

    // Get Fine By Id
    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        return ResponseEntity.ok(fineService.getFineById(id));
    }

    // Mark Fine Paid
    @PutMapping("/{id}/pay")
    public ResponseEntity<Fine> payFine(@PathVariable Long id) {
        return ResponseEntity.ok(fineService.markFinePaid(id));
    }

    // Delete Fine
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFine(@PathVariable Long id) {

        fineService.deleteFine(id);

        return ResponseEntity.ok("Fine deleted successfully.");
    }

}