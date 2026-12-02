package com.suraj.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.suraj.library.entity.Fine;
import com.suraj.library.exception.ResourceNotFoundException;
import com.suraj.library.repository.FineRepository;

@Service
public class FineService {

    private final FineRepository fineRepository;

    public FineService(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    // Get all fines
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // Get fine by ID
    public Fine getFineById(Long id) {
        return fineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fine not found with ID : " + id));
    }

    // Save Fine
    public Fine saveFine(Fine fine) {
        return fineRepository.save(fine);
    }

    // Mark Fine as Paid
    public Fine markFinePaid(Long id) {

        Fine fine = getFineById(id);

        fine.setPaid(true);

        return fineRepository.save(fine);
    }

    // Delete Fine
    public void deleteFine(Long id) {

        Fine fine = getFineById(id);

        fineRepository.delete(fine);
    }

}