package com.apex.sport.controller;

import com.apex.sport.model.Complaint;
import com.apex.sport.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintController {

    @Autowired
    private ComplaintRepository complaintRepository;

    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    @PostMapping
    public Complaint submitComplaint(@RequestBody Complaint complaint) {
        if (complaint == null) {
            throw new IllegalArgumentException("Complaint cannot be null");
        }
        return complaintRepository.save(complaint);
    }
}
