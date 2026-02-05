package com.apex.sport.controller;

import com.apex.sport.model.CustomerReturn;
import com.apex.sport.repository.CustomerReturnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnRepository customerReturnRepository;

    @GetMapping
    public List<CustomerReturn> getAllReturns() {
        return customerReturnRepository.findAll();
    }

    @PostMapping
    public CustomerReturn createReturn(@RequestBody CustomerReturn customerReturn) {
        if (customerReturn == null) {
            throw new IllegalArgumentException("Customer return cannot be null");
        }
        return customerReturnRepository.save(customerReturn);
    }
}
