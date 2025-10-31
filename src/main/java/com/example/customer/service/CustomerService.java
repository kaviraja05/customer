package com.example.customer.service;

import com.example.customer.entity.Customer;
import com.example.customer.repo.CustomerRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepo repo;
    public CustomerService(CustomerRepo repo) { this.repo = repo; }

    public List<Customer> getAll() { return repo.findAll(); }
    public Customer getById(Long id) { return repo.findById(id).orElse(null); }
    public Customer save(Customer customer) { return repo.save(customer); }
}